package ru.otus.dao;

import ru.otus.domain.BookComment;

import java.util.List;
import java.util.Optional;

public interface BookCommentDao {
    List<BookComment> findAll();
    Optional<BookComment> findById(Long id);
    List<BookComment> findByBookId(Long bookId);
    BookComment save(BookComment comment);
    void deleteById(Long id);
}
