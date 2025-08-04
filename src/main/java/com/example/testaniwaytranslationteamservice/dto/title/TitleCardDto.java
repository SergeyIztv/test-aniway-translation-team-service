package com.example.testaniwaytranslationteamservice.dto.title;

import com.example.testaniwaytranslationteamservice.entity.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TitleCardDto {
    private Long id;
    private String name;
    private String originalName;
    private String description;
    private Status status;
    private int year;
    private String backgroundImageUrl;
}
