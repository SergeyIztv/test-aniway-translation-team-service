package com.example.testaniwaytranslationteamservice.repository;

import com.example.testaniwaytranslationteamservice.dto.title.TitleCardDto;
import com.example.testaniwaytranslationteamservice.entity.Title;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TitleRepository extends JpaRepository<Title, Long> {
    Optional<Title> findByName(String name);

    @Query("SELECT new com.example.testaniwaytranslationteamservice.dto.title.TitleCardDto" +
            "(t.id, t.name, t.originalName, t.description, t.status, t.year, t.backgroundImageUrl)" +
            "FROM Title t")
    Page<TitleCardDto> findAllTitleCards(Pageable pageable);
}
