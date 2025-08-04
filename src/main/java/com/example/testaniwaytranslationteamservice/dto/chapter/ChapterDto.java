package com.example.testaniwaytranslationteamservice.dto.chapter;

import com.example.testaniwaytranslationteamservice.entity.Chapter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChapterDto {
    private Long id;
    private Long titleId;
    private String name;
    private int number;
    private int volume;
    private int views;
    private int likes;
    private int numberOfPages;
    private LocalDate createdAt;
    private BigDecimal cost;

    public static ChapterDto toDto(Chapter chapter) {
        return ChapterDto
                .builder()
                .id(chapter.getId())
                .titleId(chapter.getTitle().getId())
                .name(chapter.getName())
                .number(chapter.getNumber())
                .volume(chapter.getVolume())
                .views(chapter.getViews())
                .likes(chapter.getLikes())
                .numberOfPages(chapter.getNumberOfPages())
                .createdAt(chapter.getCreatedAt())
                .cost(chapter.getCost())
                .build();
    }
}
