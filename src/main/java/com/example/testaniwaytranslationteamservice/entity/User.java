package com.example.testaniwaytranslationteamservice.entity;

import jakarta.persistence.*;
import lombok.*;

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
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username")
    private String username;

    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private Role role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private Set<UserTeam> userTeamsInfo;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private Set<UserTitle> userTitlesInfo;

    @OneToMany(mappedBy = "user")
    private Set<UserChapter> userChaptersInfo;
}
