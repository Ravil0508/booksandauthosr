package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import ru.otus.dao.jdbc.AuthorDaoImpl;
import ru.otus.domain.Author;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@JdbcTest
@Import(AuthorDaoImpl.class)
@DisplayName("AuthorDao Tests")
class AuthorDaoImplTest {

    @Autowired
    private AuthorDaoImpl authorDaoImpl;

    @Test
    @DisplayName("Должен найти всех авторов")
    void shouldFindAllAuthors() {
        Author author1 = new Author(null, "Author 1");
        Author author2 = new Author(null, "Author 2");
        authorDaoImpl.save(author1);
        authorDaoImpl.save(author2);

        List<Author> authors = authorDaoImpl.findAll();

        assertThat(authors).hasSizeGreaterThanOrEqualTo(2);
        assertThat(authors).extracting(Author::getFullName).contains("Author 1", "Author 2");
    }

    @Test
    @DisplayName("Должен найти автора по ID")
    void shouldFindAuthorById() {
        Author author = new Author(null, "Test Author");
        Author saved = authorDaoImpl.save(author);

        Optional<Author> found = authorDaoImpl.findById(saved.getAuthorId());

        assertThat(found).isPresent();
        assertThat(found.get().getFullName()).isEqualTo("Test Author");
    }

    @Test
    @DisplayName("Должен создать нового автора")
    void shouldInsertAuthor() {
        Author author = new Author(null, "New Author");

        Author saved = authorDaoImpl.save(author);

        assertThat(saved.getAuthorId()).isNotNull();
        assertThat(saved.getFullName()).isEqualTo("New Author");
    }

    @Test
    @DisplayName("Должен обновить существующего автора")
    void shouldUpdateAuthor() {
        Author author = new Author(null, "Original Name");
        Author saved = authorDaoImpl.save(author);

        saved.setFullName("Updated Name");
        authorDaoImpl.save(saved);

        Optional<Author> found = authorDaoImpl.findById(saved.getAuthorId());
        assertThat(found).isPresent();
        assertThat(found.get().getFullName()).isEqualTo("Updated Name");
    }

    @Test
    @DisplayName("Должен удалить автора по ID")
    void shouldDeleteAuthorById() {
        Author author = new Author(null, "To Delete");
        Author saved = authorDaoImpl.save(author);

        authorDaoImpl.deleteById(saved.getAuthorId());

        Optional<Author> found = authorDaoImpl.findById(saved.getAuthorId());
        assertThat(found).isEmpty();
    }
}
