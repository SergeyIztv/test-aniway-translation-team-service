package com.example.testaniwaytranslationteamservice.repository;

import com.example.testaniwaytranslationteamservice.dto.chapter.ChapterDto;
import com.example.testaniwaytranslationteamservice.entity.Chapter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ChapterRepository extends JpaRepository<Chapter, Long> {
    @Query("SELECT new " +
            "com.example.testaniwaytranslationteamservice.dto.chapter.ChapterDto" +
            "(c.id, c.title.id, c.name, c.number, c.volume, c.views, c.likes, c.numberOfPages," +
            " c.createdAt, c.cost) FROM Chapter c WHERE c.title.id = :titleId")
    Page<ChapterDto> findChaptersFromTitle(Long titleId, Pageable pageable);

    Optional<Chapter> findChapterByName(String name);

    Optional<Chapter> findChapterById(Long id);
}
