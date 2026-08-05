package ru.otus.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.otus.controller.dto.BookCommentCreateRequestDto;
import ru.otus.controller.dto.BookCommentResponseDto;
import ru.otus.controller.exception.NotFoundException;
import ru.otus.domain.BookComment;
import ru.otus.service.BookCommentService;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/booksandauthors")
@RequiredArgsConstructor
public class BookCommentController {

    private final BookCommentService bookCommentService;

    @GetMapping("/comments")
    public ResponseEntity<List<BookCommentResponseDto>> getAllComments() {
        log.info("Запрос на получение всех комментариев");
        List<BookCommentResponseDto> comments = bookCommentService.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/comment/{id}")
    public ResponseEntity<BookCommentResponseDto> getCommentById(@PathVariable Long id) {
        log.info("Запрос на получение комментария по id: {}", id);
        BookComment comment = bookCommentService.findById(id)
                .orElseThrow(() -> new NotFoundException("Комментарий с идентификатором " + id + " не найден"));
        return ResponseEntity.ok(toResponseDto(comment));
    }

    @GetMapping("/book/{id}/comments")
    public ResponseEntity<List<BookCommentResponseDto>> getCommentsByBookId(@PathVariable Long id) {
        log.info("Запрос на получение комментариев для книги id: {}", id);
        List<BookCommentResponseDto> comments = bookCommentService.findByBookId(id).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(comments);
    }

    @PostMapping("/comment")
    public ResponseEntity<BookCommentResponseDto> createComment(@Valid @RequestBody BookCommentCreateRequestDto request) {
        log.info("Запрос на создание комментария: bookId={}, comment={}", request.getBookId(), request.getComment());
        BookComment comment = bookCommentService.create(request.getBookId(), request.getComment());
        return ResponseEntity.ok(toResponseDto(comment));
    }

    @DeleteMapping("/comment/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComment(@PathVariable Long id) {
        log.info("Запрос на удаление комментария по id: {}", id);
        bookCommentService.deleteById(id);
    }

    private BookCommentResponseDto toResponseDto(BookComment comment) {
        return BookCommentResponseDto.builder()
                .commentId(comment.getCommentId())
                .bookId(comment.getBookId())
                .comment(comment.getComment())
                .build();
    }
}
