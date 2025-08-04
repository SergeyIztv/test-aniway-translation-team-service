package com.example.testaniwaytranslationteamservice.service;

import com.example.testaniwaytranslationteamservice.dto.title.*;
import com.example.testaniwaytranslationteamservice.entity.Team;
import com.example.testaniwaytranslationteamservice.entity.Title;
import com.example.testaniwaytranslationteamservice.exception.team.TeamNotFoundException;
import com.example.testaniwaytranslationteamservice.exception.title.TitleNotFoundException;
import com.example.testaniwaytranslationteamservice.repository.ChapterRepository;
import com.example.testaniwaytranslationteamservice.repository.TeamRepository;
import com.example.testaniwaytranslationteamservice.repository.TitleRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Service
@Validated
public class TitleService {
    TitleRepository titleRepository;
    ChapterRepository chapterRepository;
    TeamRepository teamRepository;


    @Autowired
    public TitleService(TitleRepository titleRepository, ChapterRepository chapterRepository, TeamRepository teamRepository) {
        this.titleRepository = titleRepository;
        this.chapterRepository = chapterRepository;
        this.teamRepository = teamRepository;
    }

    public TitleDto getTitleById(long id) throws TitleNotFoundException {
        return TitleDto.toDto(titleRepository.findById(id)
                .orElseThrow(() -> new TitleNotFoundException("Id: " + id)));
    }

    @Cacheable(value = "titles", key = "{#page, #size}", condition = "#page < 4")
    public List<TitleCardDto> getAllTitles(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return titleRepository.findAllTitleCards(pageable).getContent();
    }

    @Transactional
    public TitleDto createTitle(@Valid CreateTitleRequest request) throws TeamNotFoundException{
        Team team = teamRepository.findByName(request.getTeamName())
                .orElseThrow(() -> new TeamNotFoundException("Name: " + request.getTeamName()));

        return TitleDto.toDto(titleRepository.save(Title
                .builder()
                .name(request.getTitleName())
                .originalName(request.getOriginalName())
                .year(request.getYear())
                .description(request.getDescription())
                .backgroundImageUrl(request.getBackgroundImageUrl())
                .ageRating(request.getAgeRating())
                .build()
        ));
    }

    @Transactional
    public TitleDto editTitle(@Valid EditTitleRequest request) throws TeamNotFoundException{
        Title title = titleRepository.findById(request.getId())
                .orElseThrow(() -> new TitleNotFoundException("Id: " + request.getId()));

        updateIfChanged(title::getName, title::setName, request.getName());
        updateIfChanged(title::getOriginalName, title::setOriginalName, request.getOriginalName());
        updateIfChanged(title::getYear, title::setYear, request.getYear());
        updateIfChanged(title::getDescription, title::setDescription, request.getDescription());
        updateIfChanged(title::getStatus, title::setStatus, request.getStatus());
        updateIfChanged(title::getBackgroundImageUrl, title::setBackgroundImageUrl, request.getBackgroundImageUrl());
        updateIfChanged(title::getAgeRating, title::setAgeRating, request.getAgeRating());

        return TitleDto.toDto(titleRepository.save(title));
    }

    private <T> void updateIfChanged(Supplier<T> getter, Consumer<T> setter, T newValue) {
        if (!Objects.equals(getter.get(), newValue)) {
            setter.accept(newValue);
        }
    }

    public void deleteTitleById(long id) throws TitleNotFoundException {
        Title title = titleRepository.findById(id)
                .orElseThrow(() -> new TitleNotFoundException("Id: " + id));
        titleRepository.delete(title);
    }

    public void likeTitle(LikeTitleRequest request) throws TitleNotFoundException {
        Title title = titleRepository.findById(request.getTitleId())
                .orElseThrow(() -> new TitleNotFoundException("Cannot like the title. Title id: " + request.getTitleId()));

        title.setLikes(title.getLikes() + 1);
    }

    public void unlikeTitle(UnlikeTitleRequest request) throws TitleNotFoundException {
        Title title = titleRepository.findById(request.getTitleId())
                .orElseThrow(() -> new TitleNotFoundException("Cannot unlike the title. Title id: " + request.getTitleId()));

        title.setLikes(title.getLikes() - 1);
    }
}
