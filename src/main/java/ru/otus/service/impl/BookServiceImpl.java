package ru.otus.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.otus.dao.AuthorDao;
import ru.otus.dao.BookDao;
import ru.otus.dao.GenreDao;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.BookComment;
import ru.otus.domain.Genre;
import ru.otus.service.BookService;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookDao bookDao;
    private final AuthorDao authorDao;
    private final GenreDao genreDao;

    public BookServiceImpl(BookDao bookDao, AuthorDao authorDao, GenreDao genreDao) {
        this.bookDao = bookDao;
        this.authorDao = authorDao;
        this.genreDao = genreDao;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Book> findAll() {
        return bookDao.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Book> findById(Long id) {
        return bookDao.findById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public List<BookComment> findCommentsByBookId(Long bookId) {
        return bookDao.findById(bookId)
                .map(Book::getComments)
                .orElseThrow(() -> new IllegalArgumentException("Книга с идентификатором: " + bookId + " не найдена."));
    }

    @Transactional
    @Override
    public Book create(String title, Long authorId, Long genreId) {
        Author author = authorDao.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Автор с идентификатором: " + authorId + " не найден."));
        Genre genre = genreDao.findById(genreId)
                .orElseThrow(() -> new IllegalArgumentException("Жанр с идентификатором: " + genreId + " не найден."));

        Book book = new Book(null, title, author, genre);
        return bookDao.save(book);
    }

    @Transactional
    @Override
    public Book update(Long id, String title, Long authorId, Long genreId) {
        Book book = bookDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Книга с идентификатором: " + id + " не найдена."));

        if (title != null) {
            book.setTitle(title);
        }

        if (authorId != null) {
            Author author = authorDao.findById(authorId)
                    .orElseThrow(() -> new IllegalArgumentException("Автор с идентификатором: " + authorId + " не найден."));
            book.setAuthor(author);
        }

        if (genreId != null) {
            Genre genre = genreDao.findById(genreId)
                    .orElseThrow(() -> new IllegalArgumentException("Жанр с идентификатором: " + genreId + " не найден."));
            book.setGenre(genre);
        }

        return bookDao.save(book);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        bookDao.deleteById(id);
    }
}
