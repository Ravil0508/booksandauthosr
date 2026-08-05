package ru.otus.service;

import ru.otus.domain.Book;
import ru.otus.domain.BookComment;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> findAll();
    Optional<Book> findById(Long id);
    List<BookComment> findCommentsByBookId(Long bookId);
    Book create(String title, Long authorId, Long genreId);
    Book update(Long id, String title, Long authorId, Long genreId);
    void deleteById(Long id);
}
