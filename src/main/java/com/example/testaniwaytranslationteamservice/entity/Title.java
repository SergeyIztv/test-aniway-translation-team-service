package com.example.testaniwaytranslationteamservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="titles")
public class Title {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "original_name")
    private String originalName;

    @Column(name = "year")
    private Integer year;

    @Column(name = "description")
    private String description;

    @Column(name = "background_image_url")
    private String backgroundImageUrl;

    @Column(name = "age_rating")
    private AgeRating ageRating;

    @Column(name = "likes")
    private int likes;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private Status status;

    @OneToMany(mappedBy = "title")
    private Set<UserTitle> userTitlesInfo;


    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;
}
