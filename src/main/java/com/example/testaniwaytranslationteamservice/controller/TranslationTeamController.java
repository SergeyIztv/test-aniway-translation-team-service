package com.example.testaniwaytranslationteamservice.controller;

import com.example.testaniwaytranslationteamservice.dto.team.*;
import com.example.testaniwaytranslationteamservice.exception.team.TeamNotFoundException;
import com.example.testaniwaytranslationteamservice.service.team.TeamService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/team")
public class TranslationTeamController {
    private final TeamService teamService;

    @GetMapping
    public ResponseEntity<Set<TeamCardDto>> getTeamsCard(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Received request to get teams card");
        Set<TeamCardDto> teamCardSet = new HashSet<>(teamService.getTeamsCard(page, size).getContent());
        log.info("Teams card received successfully");
        return ResponseEntity.ok(teamCardSet);
    }

    @GetMapping("/{team_name}")
    public ResponseEntity<TeamDto> getTeam(@PathVariable String team_name) {
        log.info("Received request to get team {}", team_name);
        TeamDto team = teamService.getTeamByName(team_name);
        log.info("Team received successfully");
        return ResponseEntity.ok(team);
    }

    @PostMapping
    public ResponseEntity<TeamDto> createTeam(@RequestBody CreateTeamRequest request) {
        log.info("Received request to create a new team: {}", request.getName());
        TeamDto createdTeam = teamService.createTeam(request);
        log.info("Team created successfully: {}", createdTeam.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTeam);
    }

    @PutMapping("/{team_name}")
    public ResponseEntity<TeamDto> editTeam(@RequestBody EditTeamRequest request, @PathVariable String team_name) {
        log.info("Received request to edit team: {}", request.getName());
        TeamDto editedTeam = teamService.editTeam(request);
        log.info("Team edited successfully: {}", editedTeam.getName());
        return ResponseEntity.ok(editedTeam);
    }

    @DeleteMapping("/{team_name}")
    public ResponseEntity<Void> deleteTeam(@PathVariable String team_name) {
        log.info("Received request to delete team {}", team_name);
        teamService.deleteTeam(team_name);
        log.info("Team deleted successfully");
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{team_name}/members")
    public ResponseEntity<TeamDto> addUserToTeam(
            @PathVariable String team_name,
            @RequestBody AddUserToTeamRequest request) {
        log.info("Received request to add user to team {}", team_name);
        TeamDto teamWithAddedUser = teamService.addUserToTeam(request);
        log.info("User added to team successfully: {}", teamWithAddedUser.getName());
        return ResponseEntity.ok(teamWithAddedUser);
    }

    @PutMapping("/{team_name}/members")
    public ResponseEntity<TeamDto> editUserInTeam(
            @PathVariable String team_name,
            @RequestBody EditUserInTeamRequest request) {
        log.info("Received request to edit user in team {}", team_name);
        TeamDto teamWithEditedUser = teamService.editUserInTeam(request);
        log.info("User edited in team successfully: {}", teamWithEditedUser.getName());
        return ResponseEntity.ok(teamWithEditedUser);
    }

    @DeleteMapping("/{team_name}/members")
    public ResponseEntity<TeamDto> deleteUserFromTeam(
            @PathVariable String team_name,
            @RequestBody DeleteUserFromTeamRequest request) {
        log.info("Received request to delete user from team {}", team_name);
        TeamDto teamWithoutUser = teamService.deleteUserFromTeam(request);
        log.info("User deleted from team successfully: {}", teamWithoutUser.getName());
        return ResponseEntity.ok(teamWithoutUser);
    }
}
