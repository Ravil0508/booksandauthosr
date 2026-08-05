package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import ru.otus.dao.jpa.GenreDaoImplJpa;
import ru.otus.domain.Genre;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Dao для работы с жанрами (JPA)")
@DataJpaTest
@Import(GenreDaoImplJpa.class)
class GenreDaoImplJpaTest {

    @Autowired
    private GenreDaoImplJpa genreDao;

    @Autowired
    private TestEntityManager em;

    @DisplayName("должен загрузить все жанры")
    @Test
    void shouldReturnCorrectGenresList() {
        List<Genre> genres = genreDao.findAll();
        assertThat(genres).isNotNull().hasSize(3)
                .allMatch(g -> g.getGenreId() != null)
                .allMatch(g -> g.getName() != null);
    }

    @DisplayName("должен загрузить жанр по id")
    @Test
    void shouldReturnCorrectGenreById() {
        Optional<Genre> genre = genreDao.findById(1L);
        assertThat(genre).isPresent()
                .get()
                .matches(g -> g.getName().equals("Роман"));
    }

    @DisplayName("должен сохранить новый жанр")
    @Test
    void shouldSaveNewGenre() {
        Genre newGenre = new Genre(null, "Фантастика");
        Genre savedGenre = genreDao.save(newGenre);
        
        assertThat(savedGenre.getGenreId()).isNotNull();
        
        Genre actualGenre = em.find(Genre.class, savedGenre.getGenreId());
        assertThat(actualGenre).isNotNull()
                .matches(g -> g.getName().equals("Фантастика"));
    }

    @DisplayName("должен обновить существующий жанр")
    @Test
    void shouldUpdateExistingGenre() {
        Genre genre = em.find(Genre.class, 1L);
        genre.setName("Исторический роман");
        
        genreDao.save(genre);
        em.flush();
        em.clear();
        
        Genre updatedGenre = em.find(Genre.class, 1L);
        assertThat(updatedGenre.getName()).isEqualTo("Исторический роман");
    }

    @DisplayName("должен удалить жанр по id")
    @Test
    void shouldDeleteGenreById() {
        Genre genre = em.find(Genre.class, 1L);
        assertThat(genre).isNotNull();
        
        genreDao.deleteById(1L);
        
        Genre deletedGenre = em.find(Genre.class, 1L);
        assertThat(deletedGenre).isNull();
    }
}
