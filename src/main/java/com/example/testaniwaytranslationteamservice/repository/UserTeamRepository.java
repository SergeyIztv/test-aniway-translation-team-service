package com.example.testaniwaytranslationteamservice.repository;

import com.example.testaniwaytranslationteamservice.entity.UserTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface UserTeamRepository extends JpaRepository<UserTeam, Long> {
    Optional<UserTeam> findByUser_usernameAndTeamId(String username, Long teamId);
    Set<UserTeam> findByTeamId(Long teamId);
}
