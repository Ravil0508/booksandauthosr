package ru.otus.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.otus.controller.dto.BookCreateRequestDto;
import ru.otus.controller.dto.BookResponseDto;
import ru.otus.controller.dto.BookEntityResponseDto;
import ru.otus.controller.dto.BookUpdateRequestDto;
import ru.otus.controller.exception.NotFoundException;
import ru.otus.dao.dto.BookDto;
import ru.otus.domain.Book;
import ru.otus.service.BookService;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/booksandauthors")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping("/books")
    public ResponseEntity<List<BookResponseDto>> getAllBooks() {
        log.info("Запрос на получение всех книг");
        List<BookResponseDto> books = bookService.findAllBooks().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(books);
    }

    @GetMapping("/book/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {
        log.info("Запрос на получение книги по id: {}", id);
        BookDto bookDto = bookService.findBookById(id)
                .orElseThrow(() -> new NotFoundException("Книга с идентификатором " + id + " не найдена"));
        return ResponseEntity.ok(toResponseDto(bookDto));
    }

    @PostMapping("/book")
    public ResponseEntity<BookEntityResponseDto> createBook(@Valid @RequestBody BookCreateRequestDto request) {
        log.info("Запрос на создание книги: title={}, authorId={}, genreId={}",
                request.getTitle(), request.getAuthorId(), request.getGenreId());
        Book book = bookService.create(request.getTitle(), request.getAuthorId(), request.getGenreId());

        return ResponseEntity.ok(toEntityResponseDto(book));
    }

    @PutMapping("/book/{id}")
    public ResponseEntity<BookEntityResponseDto> updateBook(@PathVariable Long id,
                                                            @RequestBody BookUpdateRequestDto request) {
        log.info("Запрос на обновление книги id={}: title={}, authorId={}, genreId={}",
                id, request.getTitle(), request.getAuthorId(), request.getGenreId());
        Book book = bookService.update(id, request.getTitle(), request.getAuthorId(), request.getGenreId());
        return ResponseEntity.ok(toEntityResponseDto(book));
    }

    @DeleteMapping("/book/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable Long id) {
        log.info("Запрос на удаление книги по id: {}", id);
        bookService.deleteById(id);
    }

    private BookResponseDto toResponseDto(BookDto bookDto) {
        return BookResponseDto.builder()
                .bookId(bookDto.getBookId())
                .title(bookDto.getTitle())
                .authorId(bookDto.getAuthorId())
                .authorName(bookDto.getAuthorName())
                .genreId(bookDto.getGenreId())
                .genreName(bookDto.getGenreName())
                .build();
    }

    private BookEntityResponseDto toEntityResponseDto(Book book) {
        return BookEntityResponseDto.builder()
                .bookId(book.getBookId())
                .title(book.getTitle())
                .authorId(book.getAuthorId())
                .genreId(book.getGenreId())
                .build();
    }
}
