package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import ru.otus.domain.Author;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@JdbcTest
@Import(AuthorDao.class)
@DisplayName("AuthorDao Tests")
class AuthorDaoTest {

    @Autowired
    private AuthorDao authorDao;

    @Test
    @DisplayName("Должен найти всех авторов")
    void shouldFindAllAuthors() {
        Author author1 = new Author(null, "Author 1");
        Author author2 = new Author(null, "Author 2");
        authorDao.save(author1);
        authorDao.save(author2);

        List<Author> authors = authorDao.findAll();

        assertThat(authors).hasSizeGreaterThanOrEqualTo(2);
        assertThat(authors).extracting(Author::getFullName).contains("Author 1", "Author 2");
    }

    @Test
    @DisplayName("Должен найти автора по ID")
    void shouldFindAuthorById() {
        Author author = new Author(null, "Test Author");
        Author saved = authorDao.save(author);

        Optional<Author> found = authorDao.findById(saved.getAuthorId());

        assertThat(found).isPresent();
        assertThat(found.get().getFullName()).isEqualTo("Test Author");
    }

    @Test
    @DisplayName("Должен создать нового автора")
    void shouldInsertAuthor() {
        Author author = new Author(null, "New Author");

        Author saved = authorDao.save(author);

        assertThat(saved.getAuthorId()).isNotNull();
        assertThat(saved.getFullName()).isEqualTo("New Author");
    }

    @Test
    @DisplayName("Должен обновить существующего автора")
    void shouldUpdateAuthor() {
        Author author = new Author(null, "Original Name");
        Author saved = authorDao.save(author);

        saved.setFullName("Updated Name");
        authorDao.save(saved);

        Optional<Author> found = authorDao.findById(saved.getAuthorId());
        assertThat(found).isPresent();
        assertThat(found.get().getFullName()).isEqualTo("Updated Name");
    }

    @Test
    @DisplayName("Должен удалить автора по ID")
    void shouldDeleteAuthorById() {
        Author author = new Author(null, "To Delete");
        Author saved = authorDao.save(author);

        authorDao.deleteById(saved.getAuthorId());

        Optional<Author> found = authorDao.findById(saved.getAuthorId());
        assertThat(found).isEmpty();
    }
}
