package com.example.testaniwaytranslationteamservice.dto.team;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeleteUserFromTeamRequest {
    private Long teamId;
    private String ownerUsername;
    private String username;
}
