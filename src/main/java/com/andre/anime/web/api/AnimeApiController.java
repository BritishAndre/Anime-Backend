package com.andre.anime.web.api;

import com.andre.anime.service.AnimeService;
import com.andre.anime.service.model.AnimeRequest;
import com.andre.anime.service.model.AnimeResponse;
import com.andre.anime.service.model.FavoriteRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/anime")
public class AnimeApiController {
    private final AnimeService animeService;

    public AnimeApiController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping
    public List<AnimeResponse> getAllAnime(){
        return animeService.findAll();
    }


    @GetMapping("/{id}")
    public AnimeResponse getAnime (@PathVariable("id") Long id){
        return animeService.findById(id);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public AnimeResponse createAnime(@Valid @RequestBody AnimeRequest request){
        return animeService.create(request);
    }


    @PutMapping("/{id}")
    public AnimeResponse updateAnime(@PathVariable("id") Long id, @Valid @RequestBody AnimeRequest request) {
        return animeService.update(id, request);
    }


    @PatchMapping("/{id}/favorite")
    public AnimeResponse setFavorite(@PathVariable("id") Long id, @Valid @RequestBody FavoriteRequest request) {
        return animeService.setFavorite(id, request.favorite());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAnime(@PathVariable("id") Long id){
            animeService.delete(id);
    }
}
