package com.andre.anime.service;

import com.andre.anime.data.entity.Anime;
import com.andre.anime.data.entity.Status;
import com.andre.anime.data.repository.AnimeRepository;
import com.andre.anime.service.model.AnimeRequest;
import com.andre.anime.service.model.AnimeResponse;
import com.andre.anime.web.exceptions.BadRequestException;
import com.andre.anime.web.exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnimeService {

    private final AnimeRepository animeRepository;
    @Value ("${spring.application.name}")
    private String spring;

    public AnimeService(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    public List<AnimeResponse> findAll() {
        return animeRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    public AnimeResponse findById(Long id) {
        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Anime not found"));
        System.out.println(spring);
        return toResponse(anime);
    }

    public AnimeResponse create(AnimeRequest request) {
        Anime anime = new Anime();
        copyRequestToEntity(request, anime);
        anime.setAddedAt(LocalDateTime.now());

        Anime saved = animeRepository.save(anime);

        return toResponse(saved);
    }

    public AnimeResponse update(Long id, AnimeRequest request) {
        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Anime not found"));
        copyRequestToEntity(request, anime);

        Anime saved = animeRepository.save(anime);

        return toResponse(saved);
    }

    // Cambia SOLO il preferito, senza toccare gli altri campi.
    // Riceve il valore da impostare (true/false) invece di "invertire" quello attuale:
    // così se arrivano due clic uguali il risultato è sempre lo stesso.
    public AnimeResponse setFavorite(Long id, boolean favorite) {
        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Anime not found"));
        anime.setFavorite(favorite);

        Anime saved = animeRepository.save(anime);

        return toResponse(saved);
    }

    public void delete(Long id) {
        if (!animeRepository.existsById(id)) {
            throw new NotFoundException("Anime not found");
        }

        animeRepository.deleteById(id);
    }

    private void copyRequestToEntity(AnimeRequest request, Anime anime) {

        if(request.watchedEpisodes() < 0 || request.totalEpisodes() < 0){
            throw new BadRequestException("Gli Episodi non possono essere negativi");
        }

        Integer watched = (request.status() == Status.COMPLETED)
                ? request.totalEpisodes()
                : request.watchedEpisodes();

        if(watched > request.totalEpisodes()){
            throw new BadRequestException("Errore nella richiesta!");
        }

        anime.setTitle(request.title());
        anime.setGenere(request.genere());
        anime.setStatus(request.status());
        anime.setWatchedEpisodes(watched);
        anime.setTotalEpisodes(request.totalEpisodes());
        anime.setRating(request.rating());
        anime.setNote(request.note());


    }

    private AnimeResponse toResponse(Anime anime) {
        return new AnimeResponse(
                anime.getId(),
                anime.getTitle(),
                anime.getGenere(),
                anime.getStatus(),
                anime.getWatchedEpisodes(),
                anime.getTotalEpisodes(),
                anime.getRating(),
                anime.getNote(),
                anime.getAddedAt(),
                anime.isFavorite()
        );
    }
}