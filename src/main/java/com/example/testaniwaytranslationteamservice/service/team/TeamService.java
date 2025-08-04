package com.example.testaniwaytranslationteamservice.service.team;

import com.example.testaniwaytranslationteamservice.dto.team.*;
import com.example.testaniwaytranslationteamservice.dto.user.UserCardDto;
import com.example.testaniwaytranslationteamservice.entity.Team;
import com.example.testaniwaytranslationteamservice.entity.User;
import com.example.testaniwaytranslationteamservice.entity.UserTeam;
import com.example.testaniwaytranslationteamservice.exception.team.*;
import com.example.testaniwaytranslationteamservice.exception.user.UserAlreadyOwnsTeamException;
import com.example.testaniwaytranslationteamservice.exception.user.UserNotFoundException;
import com.example.testaniwaytranslationteamservice.repository.TeamRepository;
import com.example.testaniwaytranslationteamservice.repository.UserRepository;
import com.example.testaniwaytranslationteamservice.repository.UserTeamRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import java.util.Set;
import java.util.stream.Collectors;


@Service
@Validated
@Slf4j
public class TeamService {
    TeamRepository teamRepository;
    UserRepository userRepository;
    UserTeamRepository userTeamRepository;

    @Autowired
    public TeamService(TeamRepository teamRepository, UserRepository userRepository, UserTeamRepository userTeamRepository) {
        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
        this.userTeamRepository = userTeamRepository;
    }

    @Transactional
    public TeamDto getTeamById(Long id) throws TeamNotFoundException {
        return TeamDto.toDto(findTeamById(id));
    }

    @Transactional
    public TeamDto getTeamByName(String name) throws TeamNotFoundException {
        Team team = findTeamByName(name);
        return TeamDto.toDto(team);
    }

    public Page<TeamCardDto> getTeamsCard(int page, int size) throws TeamNotFoundException {
        Pageable pageable = PageRequest.of(page, size);
        return teamRepository.findAllTeamCards(pageable);
    }

    @Transactional
    public TeamDto createTeam(@Valid CreateTeamRequest request)
            throws UserNotFoundException, UserAlreadyOwnsTeamException, TeamAlreadyExistsException  {
        User owner = findUserByUsername(request.getOwnerUsername());
        if(teamRepository.findByOwner(owner).isPresent()) {
            throw new UserAlreadyOwnsTeamException("User id:" + owner.getId());
        }

        if(teamRepository.findByName(request.getName()).isPresent()) {
            throw new TeamAlreadyExistsException("Team name: " + request.getName());
        }
        Team team = teamRepository.save(Team
                .builder()
                .owner(owner)
                .name(request.getName())
                .description(request.getDescription())
                .avatarUrl(request.getAvatarUrl())
                .build());

        return TeamDto.toDto(team);
    }

    @Transactional
    public TeamDto editTeam(@Valid EditTeamRequest request) throws TeamNotFoundException, UserNotFoundException {
        Team team = findTeamByName(request.getName());
        User owner = findUserByUsername(request.getOwnerUsername());

        checkOwnership(team, owner);

        team.setName(request.getName());
        team.setDescription(request.getDescription());

        return TeamDto.toDto(teamRepository.save(team));
    }

    private void checkOwnership(Team team, User user) throws UserIsNotAnOwnerOfTeamException {
        if(!team.getOwner().equals(user)){
            throw new UserIsNotAnOwnerOfTeamException("User id: " + user.getId());
        }
    }

    @Transactional
    public void deleteTeam(String name) throws TeamNotFoundException {
        teamRepository.deleteByName(name)
                .orElseThrow(() -> new TeamNotFoundException("Cannot delete team with name: " + name));
    }

    @Transactional
    public TeamDto addUserToTeam(@Valid AddUserToTeamRequest request) throws TeamNotFoundException, UserNotFoundException, UserIsAlreadyOnTeamException {
        Team team = findTeamById(request.getTeamId());
        User user = findUserByUsername(request.getUsername());

        if (isTeamOwner(team, user)) {
            throw new UserIsAlreadyAnOwnerOfTeamException(
                    "You can't add him as a team member." + " User id: "
                            + user.getId() + ". Team id: " + team.getId());
        }
        if (isUserInTeam(team, user)) {
            throw new UserIsAlreadyOnTeamException("User id: " + user.getId() + ". Team id: " + team.getId());
        }

        UserTeam userTeam = UserTeam
                .builder()
                .user(user)
                .team(team)
                .role(request.getRole())
                .build();

        userTeamRepository.save(userTeam);

        Team updatedTeam = findTeamById(team.getId());
        return TeamDto.toDto(updatedTeam);
    }

    private boolean isTeamOwner(Team team, User user) {
        return team.getOwner().equals(user);
    }

    private boolean isUserInTeam(Team team, User user) {
        return team.getUserTeamsInfo().stream()
                .anyMatch(userTeam -> userTeam.getUser().equals(user));
    }

    @Transactional
    public TeamDto editUserInTeam(@Valid EditUserInTeamRequest request) throws TeamNotFoundException, UserNotFoundException, UserInTeamNotFoundException {
        Team team = findTeamById(request.getTeamId());
        User user = findUserByUsername(request.getUsername());
        UserTeam userTeam = findUserTeam(request.getUsername(), request.getTeamId());

        userTeam.setRole(request.getRole());

        return TeamDto.toDto(teamRepository.save(team));
    }

    @Transactional
    public TeamDto deleteUserFromTeam(@Valid DeleteUserFromTeamRequest request) throws TeamNotFoundException, UserNotFoundException, UserInTeamNotFoundException {
        Team team = findTeamById(request.getTeamId());
        User user = findUserByUsername(request.getUsername());
        UserTeam userTeam = findUserTeam(request.getUsername(), request.getTeamId());

        userTeamRepository.delete(userTeam);

        team = findTeamById(team.getId());
        return TeamDto.toDto(team);
    }

    private Team findTeamById(Long id) throws TeamNotFoundException {
        return teamRepository.findById(id)
                .orElseThrow(() -> new TeamNotFoundException("Id: " + id));
    }

    private Team findTeamByName(String name) throws TeamNotFoundException {
        return teamRepository.findByName(name)
                .orElseThrow(() -> new TeamNotFoundException("Name: " + name));
    }

    private User findUserByUsername(String username) throws UserNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("Name: " + username)
                );
    }


    private UserTeam findUserTeam(String username, Long teamId) throws UserInTeamNotFoundException {
        return userTeamRepository.findByUser_usernameAndTeamId(username, teamId)
                .orElseThrow(() -> new UserInTeamNotFoundException("Username: " + username + " Team id: " + teamId));
    }
}
