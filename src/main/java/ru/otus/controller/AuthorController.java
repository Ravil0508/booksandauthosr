package ru.otus.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.otus.controller.dto.AuthorResponseDto;
import ru.otus.controller.exception.NotFoundException;
import ru.otus.domain.Author;
import ru.otus.service.AuthorService;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/booksandauthors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping("/authors")
    public ResponseEntity<List<AuthorResponseDto>> getAllAuthors() {
        log.info("Запрос на получение всех авторов");
        List<AuthorResponseDto> authors = authorService.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(authors);
    }

    @GetMapping("/author/{id}")
    public ResponseEntity<AuthorResponseDto> getAuthorById(@PathVariable Long id) {
        log.info("Запрос на получение автора по id: {}", id);
        Author author = authorService.findById(id)
                .orElseThrow(() -> new NotFoundException("Автор с идентификатором " + id + " не найден"));
        return ResponseEntity.ok(toResponseDto(author));
    }

    private AuthorResponseDto toResponseDto(Author author) {
        return AuthorResponseDto.builder()
                .authorId(author.getAuthorId())
                .fullName(author.getFullName())
                .build();
    }
}
