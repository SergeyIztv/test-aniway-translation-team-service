package com.example.testaniwaytranslationteamservice.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="teams")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private int likes;

    private int subscriptions;

    @Column(name = "title_count")
    private int titleCount;

    @Column(name = "chapter_count")
    private int chapterCount;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "owner_id", referencedColumnName = "id")
    private User owner;

    @OneToMany(mappedBy = "team")
    private Set<Chapter> chapters;

    @OneToMany(mappedBy = "team")
    @JsonManagedReference
    private Set<UserTeam> userTeamsInfo;
}
