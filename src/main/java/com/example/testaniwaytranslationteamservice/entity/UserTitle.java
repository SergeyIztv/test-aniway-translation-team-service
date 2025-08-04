package com.example.testaniwaytranslationteamservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user_title")
public class UserTitle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "title_id")
    private Title title;

    @Column(name = "is_liked")
    private Boolean isLiked;

    @Column(name = "is_readed")
    private Boolean isReaded;
}
