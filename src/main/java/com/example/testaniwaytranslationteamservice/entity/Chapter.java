package com.example.testaniwaytranslationteamservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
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
@Table(name="chapters")
public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int number;

    private int volume;

    private int views;

    private int likes;

    @Column(name = "number_of_pages")
    private int numberOfPages;

    @Column(name = "created_at", updatable = false)
    private LocalDate createdAt;

    private BigDecimal cost;

    @OneToMany(mappedBy = "chapter")
    private Set<UserChapter> userChaptersInfo;

    @ManyToOne
    @JoinColumn(name = "title_id")
    private Title title;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;
}
