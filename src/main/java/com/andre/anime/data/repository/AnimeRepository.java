package com.andre.anime.data.repository;

import com.andre.anime.data.entity.Anime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimeRepository extends JpaRepository<Anime,Long> {

}
