package com.example.testaniwaytranslationteamservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user_chapters")
public class UserChapter {
    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "chapter_id")
    private Chapter chapter;

    @Column(name = "is_liked")
    private Boolean isLiked;

    @Column(name = "is_readed")
    private Boolean isReaded;
}
