package ru.otus.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import ru.otus.dao.jdbc.AuthorDaoImpl;
import ru.otus.dao.jdbc.BookDaoImpl;
import ru.otus.dao.jdbc.GenreDaoImpl;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.Genre;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@JdbcTest
@Import({BookDaoImpl.class, AuthorDaoImpl.class, GenreDaoImpl.class})
@DisplayName("BookDao Tests")
class BookDaoImplTest {

    @Autowired
    private BookDaoImpl bookDaoImpl;

    @Autowired
    private AuthorDaoImpl authorDaoImpl;

    @Autowired
    private GenreDaoImpl genreDaoImpl;

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    private Author testAuthor;
    private Genre testGenre;

    @BeforeEach
    void setUp() {
        testAuthor = new Author(null, "Test Author");
        testAuthor = authorDaoImpl.save(testAuthor);

        testGenre = new Genre(null, "Test Genre");
        testGenre = genreDaoImpl.save(testGenre);
    }

    @Test
    @DisplayName("Должен найти все книги")
    void shouldFindAllBooks() {
        Book book1 = new Book(null, "Book 1", testAuthor, testGenre);
        Book book2 = new Book(null, "Book 2", testAuthor, testGenre);
        bookDaoImpl.save(book1);
        bookDaoImpl.save(book2);

        List<Book> books = bookDaoImpl.findAll();

        assertThat(books).hasSizeGreaterThanOrEqualTo(2);
        assertThat(books).extracting(Book::getTitle).contains("Book 1", "Book 2");
    }

    @Test
    @DisplayName("Должен найти книгу по ID")
    void shouldFindBookById() {
        Book book = new Book(null, "Test Book", testAuthor, testGenre);
        Book saved = bookDaoImpl.save(book);

        Optional<Book> found = bookDaoImpl.findById(saved.getBookId());

        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Test Book");
        assertThat(found.get().getAuthor().getFullName()).isEqualTo("Test Author");
        assertThat(found.get().getGenre().getName()).isEqualTo("Test Genre");
    }

    @Test
    @DisplayName("Должен вернуть пустой Optional для несуществующего ID")
    void shouldReturnEmptyForNonExistentId() {
        Optional<Book> found = bookDaoImpl.findById(999L);

        assertThat(found).isEmpty();
    }

    @Test
    @DisplayName("Должен создать новую книгу")
    void shouldInsertBook() {
        Book book = new Book(null, "New Book", testAuthor, testGenre);

        Book saved = bookDaoImpl.save(book);

        assertThat(saved.getBookId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("New Book");

        Optional<Book> found = bookDaoImpl.findById(saved.getBookId());
        assertThat(found).isPresent();
    }

    @Test
    @DisplayName("Должен обновить существующую книгу")
    void shouldUpdateBook() {
        Book book = new Book(null, "Original Title", testAuthor, testGenre);
        Book saved = bookDaoImpl.save(book);

        saved.setTitle("Updated Title");
        bookDaoImpl.save(saved);

        Optional<Book> found = bookDaoImpl.findById(saved.getBookId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Updated Title");
    }

    @Test
    @DisplayName("Должен удалить книгу по ID")
    void shouldDeleteBookById() {
        Book book = new Book(null, "To Delete", testAuthor, testGenre);
        Book saved = bookDaoImpl.save(book);

        bookDaoImpl.deleteById(saved.getBookId());

        Optional<Book> found = bookDaoImpl.findById(saved.getBookId());
        assertThat(found).isEmpty();
    }
}
