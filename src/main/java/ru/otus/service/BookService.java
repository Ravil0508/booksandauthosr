package ru.otus.service;

import ru.otus.dao.dto.BookDto;
import ru.otus.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<BookDto> findAllBooks();
    List<Book> findAll();
    Optional<BookDto> findBookById(Long id);
    Optional<Book> findById(Long id);
    Book create(String title, Long authorId, Long genreId);
    Book update(Long id, String title, Long authorId, Long genreId);
    void deleteById(Long id);
}
