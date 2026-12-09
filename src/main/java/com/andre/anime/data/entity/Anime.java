package com.andre.anime.data.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Entity
@Table(name = "ANIME")
@Data
public class Anime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Long id;

    @Column(name="TITLE", nullable = false)
    private String title;

    @Column(name = "GENERE")
    private String genere;

    @Column(name = "STATUS",nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "WATCHED_EPISODES")
    private Integer watchedEpisodes;

    @Column(name = "TOTAL_EPISODES")
    private Integer totalEpisodes;

    @Column(name = "RATING")
    private Integer rating;

    @Column(name = "NOTE")
    private String note;

    @Column(name = "ADDED_AT")
    private LocalDateTime addedAt;

    @Column(name = "FAVORITE", nullable = false)
    private boolean favorite = false;

}
