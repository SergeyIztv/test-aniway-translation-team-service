package com.example.testaniwaytranslationteamservice.dto.title;

import com.example.testaniwaytranslationteamservice.entity.AgeRating;
import com.example.testaniwaytranslationteamservice.entity.Status;
import com.example.testaniwaytranslationteamservice.entity.Title;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TitleDto {
    private Long id;
    private String name;
    private String originalName;
    private int year;
    private String description;
    private String backgroundImageUrl;
    private AgeRating ageRating;
    private int likes;
    private Status status;

    public static TitleDto toDto(Title title) {
        return TitleDto
                .builder()
                .id(title.getId())
                .name(title.getName())
                .originalName(title.getOriginalName())
                .year(title.getYear())
                .description(title.getDescription())
                .backgroundImageUrl(title.getBackgroundImageUrl())
                .ageRating(title.getAgeRating())
                .likes(title.getLikes())
                .status(title.getStatus())
                .build();
    }
}
