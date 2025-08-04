package com.example.testaniwaytranslationteamservice.dto.title;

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
public class UnlikeTitleRequest {
    @NotNull
    private Long titleId;

    @NotNull
    private Long userId;
}
