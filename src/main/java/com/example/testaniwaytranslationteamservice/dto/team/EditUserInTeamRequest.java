package com.example.testaniwaytranslationteamservice.dto.team;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EditUserInTeamRequest {
    @NotNull(message = "Team Id cannot be null")
    private Long teamId;

    @NotBlank(message = "Owner username cannot be blank")
    private String ownerUsername;

    @NotBlank(message = "Username cannot be blank")
    private String username;

    @NotBlank(message = "User role cannot be blank")
    @Size(min = 3, max = 20, message = "Role must be between 3 and 20 characters")
    private String role;
}
