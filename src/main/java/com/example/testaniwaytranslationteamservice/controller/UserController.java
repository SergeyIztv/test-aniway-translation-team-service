package com.example.testaniwaytranslationteamservice.controller;

import com.example.testaniwaytranslationteamservice.dto.user.CreateUserRequest;
import com.example.testaniwaytranslationteamservice.dto.user.UserCardDto;
import com.example.testaniwaytranslationteamservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserCardDto> getUser(@PathVariable Long id) {
        log.info("Received request to get an user {}", id);
        UserCardDto user = userService.getUserById(id);
        log.info("User received successfully");
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<UserCardDto> createUser(@RequestBody CreateUserRequest request) {
        log.info("Received request to create an user");
        UserCardDto createdUser = userService.createUser(request);
        log.info("User created successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }
}
