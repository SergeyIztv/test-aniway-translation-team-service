package com.example.testaniwaytranslationteamservice.dto.title;

import com.example.testaniwaytranslationteamservice.entity.AgeRating;
import com.example.testaniwaytranslationteamservice.entity.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EditTitleRequest {
    private Long id;
    private String name;
    private String originalName;
    private String description;
    private Status status;
    private String backgroundImageUrl;
    private int year;
    private AgeRating ageRating;
}
