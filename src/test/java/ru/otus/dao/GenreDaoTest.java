package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import ru.otus.domain.Genre;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@JdbcTest
@Import(GenreDao.class)
@DisplayName("GenreDao Tests")
class GenreDaoTest {

    @Autowired
    private GenreDao genreDao;

    @Test
    @DisplayName("Должен найти все жанры")
    void shouldFindAllGenres() {
        Genre genre1 = new Genre(null, "Genre 1");
        Genre genre2 = new Genre(null, "Genre 2");
        genreDao.save(genre1);
        genreDao.save(genre2);

        List<Genre> genres = genreDao.findAll();

        assertThat(genres).hasSizeGreaterThanOrEqualTo(2);
        assertThat(genres).extracting(Genre::getName).contains("Genre 1", "Genre 2");
    }

    @Test
    @DisplayName("Должен найти жанр по ID")
    void shouldFindGenreById() {
        Genre genre = new Genre(null, "Test Genre");
        Genre saved = genreDao.save(genre);

        Optional<Genre> found = genreDao.findById(saved.getGenreId());

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Test Genre");
    }

    @Test
    @DisplayName("Должен создать новый жанр")
    void shouldInsertGenre() {
        Genre genre = new Genre(null, "New Genre");

        Genre saved = genreDao.save(genre);

        assertThat(saved.getGenreId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("New Genre");
    }

    @Test
    @DisplayName("Должен обновить существующий жанр")
    void shouldUpdateGenre() {
        Genre genre = new Genre(null, "Original Name");
        Genre saved = genreDao.save(genre);

        saved.setName("Updated Name");
        genreDao.save(saved);

        Optional<Genre> found = genreDao.findById(saved.getGenreId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Updated Name");
    }

    @Test
    @DisplayName("Должен удалить жанр по ID")
    void shouldDeleteGenreById() {
        Genre genre = new Genre(null, "To Delete");
        Genre saved = genreDao.save(genre);

        genreDao.deleteById(saved.getGenreId());

        Optional<Genre> found = genreDao.findById(saved.getGenreId());
        assertThat(found).isEmpty();
    }
}
