package com.example.testaniwaytranslationteamservice.repository;

import com.example.testaniwaytranslationteamservice.entity.UserChapter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserChapterRepository extends JpaRepository<UserChapter, Long> {
}
