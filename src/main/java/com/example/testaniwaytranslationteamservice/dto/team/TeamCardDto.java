package com.example.testaniwaytranslationteamservice.dto.team;

import com.example.testaniwaytranslationteamservice.entity.Team;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamCardDto {
    private Long id;
    private String name;
    private int titleCount;
    private int likes;
    private int subscriptions;
    private String avatarUrl;

    public static TeamCardDto toDto(Team team) {
        return TeamCardDto
                .builder()
                .id(team.getId())
                .name(team.getName())
                .titleCount(team.getTitleCount())
                .likes(team.getLikes())
                .subscriptions(team.getSubscriptions())
                .avatarUrl(team.getAvatarUrl())
                .build();
    }
}
