package com.example.testaniwaytranslationteamservice.controller;

import com.example.testaniwaytranslationteamservice.dto.chapter.ChapterDto;
import com.example.testaniwaytranslationteamservice.dto.chapter.CreateChapterRequest;
import com.example.testaniwaytranslationteamservice.dto.chapter.EditChapterRequest;
import com.example.testaniwaytranslationteamservice.service.ChapterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/title/{title_id}/chapter")
public class ChapterController {
    private final ChapterService chapterService;

    @GetMapping
    public ResponseEntity<Set<ChapterDto>> getChapters(
            @PathVariable Long title_id,
            @RequestParam int page,
            @RequestParam int size) {
        log.info("Received request to get the chapters of title");
        Set<ChapterDto> chaptersSet = new HashSet<>(chapterService.getChaptersByTitle(title_id, page, size).getContent());
        log.info("Chapters received successfully");
        return ResponseEntity.ok(chaptersSet);
    }

    @PostMapping
    public ResponseEntity<ChapterDto> createChapter(
            @PathVariable Long title_id,
            @RequestBody CreateChapterRequest request){
        log.info("Received request to create a new chapter");
        ChapterDto createdChapter = chapterService.createChapter(request);
        log.info("Chapter created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(createdChapter);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChapterDto> editChapter(
            @PathVariable Long title_id,
            @PathVariable Long id,
            @RequestBody EditChapterRequest request){
        log.info("Received request to edit the chapter");
        ChapterDto editedChapter = chapterService.editChapter(request);
        log.info("Chapter edited successfully");
        return ResponseEntity.ok(editedChapter);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChapter(
            @PathVariable Long title_id,
            @PathVariable Long id) {
        log.info("Received request to delete the chapter");
        chapterService.deleteChapter(id);
        log.info("Chapter deleted successfully");
        return ResponseEntity.noContent().build();
    }
}
