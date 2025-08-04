package com.example.testaniwaytranslationteamservice.repository;

import com.example.testaniwaytranslationteamservice.entity.UserTitle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserTitleRepository extends JpaRepository<UserTitle, Long> {
    Optional<UserTitle> findByUserId(Long userId);
}
