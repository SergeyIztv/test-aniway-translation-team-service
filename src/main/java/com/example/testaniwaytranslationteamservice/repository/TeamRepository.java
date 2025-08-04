package com.example.testaniwaytranslationteamservice.repository;

import com.example.testaniwaytranslationteamservice.dto.team.TeamCardDto;
import com.example.testaniwaytranslationteamservice.entity.Team;
import com.example.testaniwaytranslationteamservice.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    Optional<Team> findByOwner(User owner);

    Optional<Team> findByName(String name);

    @Query("SELECT new com.example.testaniwaytranslationteamservice.dto.team.TeamCardDto" +
            "(t.id, t.name, t.titleCount, t.likes, t.subscriptions, t.avatarUrl) FROM Team t")
    Page<TeamCardDto> findAllTeamCards(Pageable pageable);

    Optional<Void> deleteByName(String name);
}
