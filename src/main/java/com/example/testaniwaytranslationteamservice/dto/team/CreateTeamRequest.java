package com.example.testaniwaytranslationteamservice.dto.team;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTeamRequest {
    @NotBlank(message = "Team name cannot be blank")
    private String name;

    @NotBlank(message = "Owner username cannot be blank")
    private String ownerUsername;

    @NotBlank(message = "Description cannot be blank")
    private String description;

    private String avatarUrl;
}
