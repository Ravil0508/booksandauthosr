package ru.otus.service;

import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.Genre;

import java.util.List;
import java.util.Optional;

public interface BookService {

    List<Book> findAll();
    Optional<Book> findById(Long id);
    Book create(String title, Long authorId, Long genreId);
    Book update(Long id, String title, Long authorId, Long genreId);
    void deleteById(Long id);
    List<Author> findAllAuthors();
    Optional<Author> findAuthorById(Long id);
    List<Genre> findAllGenres();
    Optional<Genre> findGenreById(Long id);
}
