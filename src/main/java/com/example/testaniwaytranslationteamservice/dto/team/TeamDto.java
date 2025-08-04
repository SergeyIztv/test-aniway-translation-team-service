package com.example.testaniwaytranslationteamservice.dto.team;

import com.example.testaniwaytranslationteamservice.dto.user.UserCardDto;
import com.example.testaniwaytranslationteamservice.entity.Team;
import com.example.testaniwaytranslationteamservice.entity.UserTeam;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TeamDto {
    private Long id;
    private UserCardDto owner;
    private List<UserCardDto> members;
    private String name;
    private String description;
    private Instant createdAt;
    private int titleCount;
    private int chapterCount;
    private int likes;
    private int subscriptions;
    private String avatarUrl;

    public static TeamDto toDto(Team team) {
        return TeamDto
                .builder()
                .id(team.getId())
                .owner(UserCardDto.toDto(team.getOwner()))
                .members(
                        Optional.ofNullable(team.getUserTeamsInfo())
                                .filter(userTeamsInfo -> !userTeamsInfo.isEmpty())
                                .orElse(new HashSet<>())
                                .stream()
                                .map(UserTeam::getUser)
                                .map(UserCardDto::toDto)
                                .limit(12)
                                .toList()
                )
                .name(team.getName())
                .description(team.getDescription())
                .createdAt(team.getCreatedAt())
                .titleCount(team.getTitleCount())
                .chapterCount(team.getChapterCount())
                .likes(team.getLikes())
                .subscriptions(team.getSubscriptions())
                .avatarUrl(team.getAvatarUrl())
                .build();
    }
}
