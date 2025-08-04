package com.example.testaniwaytranslationteamservice.service;

import com.example.testaniwaytranslationteamservice.dto.chapter.ChapterDto;
import com.example.testaniwaytranslationteamservice.dto.chapter.CreateChapterRequest;
import com.example.testaniwaytranslationteamservice.dto.chapter.EditChapterRequest;
import com.example.testaniwaytranslationteamservice.entity.Chapter;
import com.example.testaniwaytranslationteamservice.entity.Title;
import com.example.testaniwaytranslationteamservice.exception.chapter.ChapterNotFoundException;
import com.example.testaniwaytranslationteamservice.exception.title.TitleNotFoundException;
import com.example.testaniwaytranslationteamservice.repository.ChapterRepository;
import com.example.testaniwaytranslationteamservice.repository.TeamRepository;
import com.example.testaniwaytranslationteamservice.repository.TitleRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Service
@Validated
public class ChapterService {
    ChapterRepository chapterRepository;
    TitleRepository titleRepository;
    TeamRepository teamRepository;

    @Autowired
    public ChapterService(ChapterRepository chapterRepository, TitleRepository
            titleRepository, TeamRepository teamRepository) {
        this.chapterRepository = chapterRepository;
        this.titleRepository = titleRepository;
        this.teamRepository = teamRepository;
    }

    public Page<ChapterDto> getChaptersByTitle(Long titleId, int page, int size) throws TitleNotFoundException {
        Title title = titleRepository.findById(titleId)
                .orElseThrow(() -> new TitleNotFoundException("Id: " + titleId));

        Pageable pageable = PageRequest.of(page, size);

        return chapterRepository.findChaptersFromTitle(titleId, pageable);
    }

    @Transactional
    public ChapterDto createChapter(@Valid CreateChapterRequest request) throws TitleNotFoundException {
        Title title = titleRepository.findById(request.getTitleId())
                .orElseThrow(() -> new TitleNotFoundException("Id: " + request.getTitleId()));

        return ChapterDto.toDto(chapterRepository.save(Chapter
                .builder()
                .name(request.getName())
                .number(request.getNumber())
                .volume(request.getVolume())
                .cost(request.getCost())
                .views(0)
                .numberOfPages(0)
                .createdAt(LocalDate.now())
                .title(title)
                .team(title.getTeam())
                .build()));
    }

    @Transactional
    public ChapterDto editChapter(@Valid EditChapterRequest request) throws TitleNotFoundException, ChapterNotFoundException {
        Chapter chapter = chapterRepository.findChapterById(request.getId())
                .orElseThrow(() -> new ChapterNotFoundException("Id: " + request.getId()));

        updateIfChanged(chapter::getName, chapter::setName, request.getName());
        updateIfChanged(chapter::getCost, chapter::setCost, request.getCost());

        return ChapterDto.toDto(chapterRepository.save(chapter));
    }

    private <T> void updateIfChanged(Supplier<T> getter, Consumer<T> setter, T newValue) {
        if (!Objects.equals(getter.get(), newValue)) {
            setter.accept(newValue);
        }
    }

    public void deleteChapter(Long chapterId) throws ChapterNotFoundException {
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new ChapterNotFoundException("Id: " +  chapterId));
        chapterRepository.delete(chapter);
    }
}
