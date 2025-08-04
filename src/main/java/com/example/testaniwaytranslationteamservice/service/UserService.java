package com.example.testaniwaytranslationteamservice.service;

import com.example.testaniwaytranslationteamservice.dto.title.LikeTitleRequest;
import com.example.testaniwaytranslationteamservice.dto.title.UnlikeTitleRequest;
import com.example.testaniwaytranslationteamservice.dto.user.CreateUserRequest;
import com.example.testaniwaytranslationteamservice.dto.user.UserCardDto;
import com.example.testaniwaytranslationteamservice.entity.Title;
import com.example.testaniwaytranslationteamservice.entity.User;
import com.example.testaniwaytranslationteamservice.entity.UserTitle;
import com.example.testaniwaytranslationteamservice.exception.title.TitleNotFoundException;
import com.example.testaniwaytranslationteamservice.exception.user.UserAlreadyLikedException;
import com.example.testaniwaytranslationteamservice.exception.user.UserAlreadyUnlikedException;
import com.example.testaniwaytranslationteamservice.exception.user.UserNotFoundException;
import com.example.testaniwaytranslationteamservice.repository.TitleRepository;
import com.example.testaniwaytranslationteamservice.repository.UserRepository;
import com.example.testaniwaytranslationteamservice.repository.UserTitleRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Set;

@Service
@Validated
public class UserService {
    private final UserRepository userRepository;
    private final UserTitleRepository userTitleRepository;
    private final TitleRepository titleRepository;

    @Autowired
    public UserService(UserRepository userRepository, UserTitleRepository userTitleRepository, TitleRepository titleRepository) {
        this.userRepository = userRepository;
        this.userTitleRepository = userTitleRepository;
        this.titleRepository = titleRepository;
    }

    public UserCardDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Id: " + id));

        return UserCardDto.toDto(user);
    }

    public UserCardDto createUser(@Valid CreateUserRequest request) {
        return UserCardDto.toDto(
                userRepository.save(User
                        .builder()
                        .username(request.getName())
                        .role(request.getRole())
                        .build()));
    }

    public void likeTitle(LikeTitleRequest request) throws UserNotFoundException, TitleNotFoundException {
        User user = findUserById(request.getUserId());
        UserTitle userTitle = findOrCreateUserTitle(user, request.getTitleId());

        if(isLiked(userTitle)) {
            throw new UserAlreadyLikedException(String.format(
                    "User %s has already liked the title %s.",
                    user.getUsername(), userTitle.getTitle().getName()));
        }

        userTitle.setIsLiked(true);
    }

    public void unlikeTitle(UnlikeTitleRequest request) throws UserNotFoundException, TitleNotFoundException {
        User user = findUserById(request.getUserId());
        UserTitle userTitle = findOrCreateUserTitle(user, request.getTitleId());

        if(!isLiked(userTitle)) {
            throw new UserAlreadyUnlikedException(String.format(
                    "User %s has not liked the title %s, so cannot unlike.",
                    user.getUsername(), userTitle.getTitle().getName()));
        }
        userTitle.setIsLiked(false);
    }

    private User findUserById(Long userId) throws UserNotFoundException {
        return userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Id: " + userId));
    }

    private UserTitle findOrCreateUserTitle(User user, Long titleId) throws TitleNotFoundException {
        return userTitleRepository.findByUserId(user.getId())
                .orElseGet(() -> createUserTitle(user, titleId));
    }

    private UserTitle createUserTitle(User user, Long titleId) throws TitleNotFoundException {
        Title title = findTitleById(titleId);
        return userTitleRepository.save(UserTitle.builder()
                .user(user)
                .title(title)
                .build());
    }

    private Title findTitleById(Long titleId) throws TitleNotFoundException {
        return titleRepository.findById(titleId)
                .orElseThrow(() -> new TitleNotFoundException("Id: " + titleId));
    }

    private boolean isLiked(UserTitle userTitle) {
        return userTitle.getIsLiked();
    }
}
