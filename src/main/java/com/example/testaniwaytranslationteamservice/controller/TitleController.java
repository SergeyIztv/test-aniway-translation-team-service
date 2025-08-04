package com.example.testaniwaytranslationteamservice.controller;

import com.example.testaniwaytranslationteamservice.dto.title.*;
import com.example.testaniwaytranslationteamservice.service.LikeService;
import com.example.testaniwaytranslationteamservice.service.TitleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/title")
public class TitleController {
    private final TitleService titleService;
    private final LikeService likeService;

    @GetMapping
    public ResponseEntity<List<TitleCardDto>> getTitlesCard(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Received request to get the titles card");
        List<TitleCardDto> titlesCardSet = titleService.getAllTitles(page, size);
        log.info("Titles card received successfully");
        return ResponseEntity.ok(titlesCardSet);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TitleDto> getTitleById(@PathVariable int id) {
        log.info("Received request to get title: {}", id);
        TitleDto title = titleService.getTitleById(id);
        log.info("Title received successfully");
        return ResponseEntity.ok(title);
    }

    @PostMapping
    public ResponseEntity<TitleDto> createTitle(@RequestBody CreateTitleRequest request) {
        log.info("Received request to create a new title");
        TitleDto createdTitle = titleService.createTitle(request);
        log.info("Title created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTitle);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TitleDto> editTitle(@PathVariable int id, @RequestBody EditTitleRequest request) {
        log.info("Received request to edit a title");
        TitleDto editedTitle = titleService.editTitle(request);
        log.info("Title edited successfully");
        return ResponseEntity.ok(editedTitle);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTitle(@PathVariable int id) {
        log.info("Received request to delete a title");
        titleService.deleteTitleById(id);
        log.info("Title removed successfully");
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/like")
    public ResponseEntity<Void> likeTitle(@PathVariable int id, @RequestBody LikeTitleRequest request) {
        log.info("Received request to like a title");
        likeService.likeTitle(request);
        log.info("Title liked successfully");
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/unlike")
    public ResponseEntity<Void> unlikeTitle(@PathVariable int id, @RequestBody UnlikeTitleRequest request) {
        log.info("Received request to unlike a title");
        likeService.unlikeTitle(request);
        log.info("Title unliked successfully");
        return ResponseEntity.noContent().build();
    }
}
