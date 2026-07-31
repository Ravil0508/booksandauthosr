package ru.otus.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.dao.AuthorRepository;
import ru.otus.domain.Author;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("AuthorService Tests")
class AuthorServiceImplTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorServiceImpl;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        testAuthor = new Author(1L, "Лев Толстой");
    }

    @Test
    @DisplayName("Должен найти всех авторов")
    void shouldFindAllAuthors() {
        List<Author> expectedAuthors = Arrays.asList(testAuthor);
        when(authorRepository.findAll()).thenReturn(expectedAuthors);

        List<Author> result = authorServiceImpl.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFullName()).isEqualTo("Лев Толстой");
        verify(authorRepository).findAll();
    }

    @Test
    @DisplayName("Должен вернуть пустой список если авторов нет")
    void shouldReturnEmptyListWhenNoAuthors() {
        when(authorRepository.findAll()).thenReturn(Collections.emptyList());

        List<Author> result = authorServiceImpl.findAll();

        assertThat(result).isEmpty();
        verify(authorRepository).findAll();
    }

    @Test
    @DisplayName("Должен найти автора по ID")
    void shouldFindAuthorById() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));

        Optional<Author> result = authorServiceImpl.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getFullName()).isEqualTo("Лев Толстой");
        verify(authorRepository).findById(1L);
    }

    @Test
    @DisplayName("Должен вернуть пустой Optional если автор не найден")
    void shouldReturnEmptyWhenAuthorNotFound() {
        when(authorRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Author> result = authorServiceImpl.findById(999L);

        assertThat(result).isEmpty();
        verify(authorRepository).findById(999L);
    }
}
