package com.example.testaniwaytranslationteamservice.controller;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

import com.example.testaniwaytranslationteamservice.dto.user.CreateUserRequest;
import com.example.testaniwaytranslationteamservice.entity.Role;
import com.example.testaniwaytranslationteamservice.entity.User;
import com.example.testaniwaytranslationteamservice.repository.UserRepository;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import io.restassured.RestAssured;
import org.testcontainers.containers.PostgreSQLContainer;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControlIntegrationTest {
    private static final Logger log = LoggerFactory.getLogger(UserControlIntegrationTest.class);
    @LocalServerPort
    private int port;

    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>(
            "postgres:16-alpine"
    );

    @BeforeAll
    static void beforeAll() {
        postgres.start();
    }

    @AfterAll
    static void afterAll() {
        postgres.stop();
    }

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "http://localhost:" + port;
        userRepository.deleteAll();
    }

    @Test
    public void testCreateUser() {
        given()
                .contentType("application/json")
                .body(CreateUserRequest
                        .builder()
                        .name("test user")
                        .role(Role.USER)
                        .build())
                .when()
                .post("/user")
                .then()
                .statusCode(HttpStatus.CREATED.value())
                .body("id", greaterThan(0))
                .body("userName", equalTo("test user"));
    }

    @Test
    public void testGetUser(){
        User createdUser = userRepository.save(User.
                builder()
                .username("test user")
                .role(Role.USER)
                .build());
        log.info("Created user in DB.");

        given()
                .contentType("application/json")
                .when()
                .get("/user/" + createdUser.getId())
                .then()
                .statusCode(HttpStatus.OK.value())
                .body("id", equalTo(createdUser.getId().intValue()))
                .body("userName", equalTo("test user"));
    }

    @Test
    public void testGetUserNotFound() {
        long nonExistingId = 999L;

        given()
                .contentType("application/json")
                .when()
                .get("/user/" + nonExistingId)
                .then()
                .statusCode(HttpStatus.BAD_REQUEST.value());
    }

}
