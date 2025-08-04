package com.example.testaniwaytranslationteamservice.dto.title;

import com.example.testaniwaytranslationteamservice.entity.AgeRating;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTitleRequest {
    @NotBlank
    private String teamName;

    @NotBlank
    private String titleName;

    @NotBlank
    private String originalName;

    @NotBlank
    private String description;

    @NotBlank
    private String backgroundImageUrl;

    @NotNull
    private int year;

    @NotNull
    private AgeRating ageRating;
}
