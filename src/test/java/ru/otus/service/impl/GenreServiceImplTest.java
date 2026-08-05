package ru.otus.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.dao.GenreDao;
import ru.otus.domain.Genre;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("GenreService Tests")
class GenreServiceImplTest {

    @Mock
    private GenreDao genreDao;

    @InjectMocks
    private GenreServiceImpl genreServiceImpl;

    private Genre testGenre;

    @BeforeEach
    void setUp() {
        testGenre = new Genre(1L, "Роман");
    }

    @Test
    @DisplayName("Должен найти все жанры")
    void shouldFindAllGenres() {
        List<Genre> expectedGenres = Arrays.asList(testGenre);
        when(genreDao.findAll()).thenReturn(expectedGenres);

        List<Genre> result = genreServiceImpl.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Роман");
        verify(genreDao).findAll();
    }

    @Test
    @DisplayName("Должен найти жанр по ID")
    void shouldFindGenreById() {
        when(genreDao.findById(1L)).thenReturn(Optional.of(testGenre));

        Optional<Genre> result = genreServiceImpl.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Роман");
        verify(genreDao).findById(1L);
    }

    @Test
    @DisplayName("Должен вернуть пустой Optional если жанр не найден")
    void shouldReturnEmptyWhenGenreNotFound() {
        when(genreDao.findById(999L)).thenReturn(Optional.empty());

        Optional<Genre> result = genreServiceImpl.findById(999L);

        assertThat(result).isEmpty();
        verify(genreDao).findById(999L);
    }
}
