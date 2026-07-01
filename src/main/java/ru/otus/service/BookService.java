package ru.otus.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.otus.dao.AuthorDao;
import ru.otus.dao.BookDao;
import ru.otus.dao.GenreDao;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.Genre;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookDao bookDao;
    private final AuthorDao authorDao;
    private final GenreDao genreDao;

    public BookService(BookDao bookDao, AuthorDao authorDao, GenreDao genreDao) {
        this.bookDao = bookDao;
        this.authorDao = authorDao;
        this.genreDao = genreDao;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookDao.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Book> findById(Long id) {
        return bookDao.findById(id);
    }

    @Transactional
    public Book create(String title, Long authorId, Long genreId) {
        Author author = authorDao.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Автор с идентификатором: " + authorId + " не найден."));
        Genre genre = genreDao.findById(genreId)
                .orElseThrow(() -> new IllegalArgumentException("Жанр с идентификатором: " + genreId + " не найден."));

        Book book = new Book(null, title, author, genre);
        return bookDao.save(book);
    }

    @Transactional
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
    public void deleteById(Long id) {
        bookDao.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Author> findAllAuthors() {
        return authorDao.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Author> findAuthorById(Long id) {
        return authorDao.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Genre> findAllGenres() {
        return genreDao.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Genre> findGenreById(Long id) {
        return genreDao.findById(id);
    }
}
