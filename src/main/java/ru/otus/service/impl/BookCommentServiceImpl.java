package ru.otus.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.otus.dao.BookCommentDao;
import ru.otus.dao.BookDao;
import ru.otus.domain.BookComment;
import ru.otus.service.BookCommentService;

import java.util.List;
import java.util.Optional;

@Service
public class BookCommentServiceImpl implements BookCommentService {

    private final BookCommentDao bookCommentDao;
    private final BookDao bookDao;

    public BookCommentServiceImpl(BookCommentDao bookCommentDao, BookDao bookDao) {
        this.bookCommentDao = bookCommentDao;
        this.bookDao = bookDao;
    }

    @Transactional(readOnly = true)
    @Override
    public List<BookComment> findAll() {
        return bookCommentDao.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<BookComment> findById(Long id) {
        return bookCommentDao.findById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public List<BookComment> findByBookId(Long bookId) {
        return bookCommentDao.findByBookId(bookId);
    }

    @Transactional
    @Override
    public BookComment create(Long bookId, String comment) {
        bookDao.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Книга с идентификатором: " + bookId + " не найдена."));
        BookComment bookComment = new BookComment(null, bookId, comment);
        return bookCommentDao.save(bookComment);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        bookCommentDao.deleteById(id);
    }
}
