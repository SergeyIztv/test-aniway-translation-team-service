package com.example.testaniwaytranslationteamservice.dto.chapter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateChapterRequest {
    @NotNull
    private Long titleId;

    @NotBlank
    private String name;

    @NotNull
    private int number;

    @NotNull
    private int volume;

    private BigDecimal cost;
}
