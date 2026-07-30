package ru.otus.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.otus.dao.BookCommentRepository;
import ru.otus.dao.BookRepository;
import ru.otus.domain.BookComment;
import ru.otus.service.BookCommentService;

import java.util.List;
import java.util.Optional;

@Service
public class BookCommentServiceImpl implements BookCommentService {

    private final BookCommentRepository bookCommentRepository;
    private final BookRepository bookRepository;

    public BookCommentServiceImpl(BookCommentRepository bookCommentRepository, BookRepository bookRepository) {
        this.bookCommentRepository = bookCommentRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<BookComment> findAll() {
        return bookCommentRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<BookComment> findById(Long id) {
        return bookCommentRepository.findById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public List<BookComment> findByBookId(Long bookId) {
        return bookCommentRepository.findByBookId(bookId);
    }

    @Transactional
    @Override
    public BookComment create(Long bookId, String comment) {
        bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Книга с идентификатором: " + bookId + " не найдена."));
        BookComment bookComment = new BookComment(null, bookId, comment);
        return bookCommentRepository.save(bookComment);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        bookCommentRepository.deleteById(id);
    }
}
