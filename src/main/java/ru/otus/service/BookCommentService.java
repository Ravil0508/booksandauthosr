package ru.otus.service;

import ru.otus.domain.BookComment;

import java.util.List;
import java.util.Optional;

public interface BookCommentService {
    List<BookComment> findAll();
    Optional<BookComment> findById(Long id);
    List<BookComment> findByBookId(Long bookId);
    BookComment create(Long bookId, String comment);
    void deleteById(Long id);
}
