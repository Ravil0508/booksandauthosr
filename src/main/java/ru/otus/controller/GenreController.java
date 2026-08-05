package ru.otus.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.otus.controller.dto.GenreResponseDto;
import ru.otus.controller.exception.NotFoundException;
import ru.otus.domain.Genre;
import ru.otus.service.GenreService;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/booksandauthors")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @GetMapping("/genres")
    public ResponseEntity<List<GenreResponseDto>> getAllGenres() {
        log.info("Запрос на получение всех жанров");
        List<GenreResponseDto> genres = genreService.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(genres);
    }

    @GetMapping("/genre/{id}")
    public ResponseEntity<GenreResponseDto> getGenreById(@PathVariable Long id) {
        log.info("Запрос на получение жанра по id: {}", id);
        Genre genre = genreService.findById(id)
                .orElseThrow(() -> new NotFoundException("Жанр с идентификатором " + id + " не найден"));
        return ResponseEntity.ok(toResponseDto(genre));
    }

    private GenreResponseDto toResponseDto(Genre genre) {
        return GenreResponseDto.builder()
                .genreId(genre.getGenreId())
                .name(genre.getName())
                .build();
    }
}
