package ru.otus.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.dao.AuthorDaoImpl;
import ru.otus.dao.BookDaoImpl;
import ru.otus.dao.GenreDaoImpl;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.Genre;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BookService Tests")
class BookServiceImplTest {

    @Mock
    private BookDaoImpl bookDaoImpl;

    @Mock
    private AuthorDaoImpl authorDaoImpl;

    @Mock
    private GenreDaoImpl genreDaoImpl;

    @InjectMocks
    private BookServiceImpl bookServiceImpl;

    private Author testAuthor;
    private Genre testGenre;
    private Book testBook;

    @BeforeEach
    void setUp() {
        testAuthor = new Author(1L, "Test Author");
        testGenre = new Genre(1L, "Test Genre");
        testBook = new Book(1L, "Test Book", testAuthor, testGenre);
    }

    @Test
    @DisplayName("Должен найти все книги")
    void shouldFindAllBooks() {
        List<Book> expectedBooks = Arrays.asList(testBook);
        when(bookDaoImpl.findAll()).thenReturn(expectedBooks);

        List<Book> result = bookServiceImpl.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Test Book");
        verify(bookDaoImpl).findAll();
    }

    @Test
    @DisplayName("Должен найти книгу по ID")
    void shouldFindBookById() {
        when(bookDaoImpl.findById(1L)).thenReturn(Optional.of(testBook));

        Optional<Book> result = bookServiceImpl.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Test Book");
        verify(bookDaoImpl).findById(1L);
    }

    @Test
    @DisplayName("Должен создать новую книгу")
    void shouldCreateBook() {
        when(authorDaoImpl.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(genreDaoImpl.findById(1L)).thenReturn(Optional.of(testGenre));
        when(bookDaoImpl.save(any(Book.class))).thenReturn(testBook);

        Book result = bookServiceImpl.create("Test Book", 1L, 1L);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Test Book");
        verify(authorDaoImpl).findById(1L);
        verify(genreDaoImpl).findById(1L);
        verify(bookDaoImpl).save(any(Book.class));
    }

    @Test
    @DisplayName("Должен выбросить исключение при создании книги с несуществующим автором")
    void shouldThrowWhenCreatingBookWithNonExistentAuthor() {
        when(authorDaoImpl.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookServiceImpl.create("Test Book", 999L, 1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Автор с идентификатором");

        verify(authorDaoImpl).findById(999L);
        verifyNoInteractions(genreDaoImpl);
        verifyNoInteractions(bookDaoImpl);
    }

    @Test
    @DisplayName("Должен выбросить исключение при создании книги с несуществующим жанром")
    void shouldThrowWhenCreatingBookWithNonExistentGenre() {
        when(authorDaoImpl.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(genreDaoImpl.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookServiceImpl.create("Test Book", 1L, 999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Жанр с идентификатором");

        verify(authorDaoImpl).findById(1L);
        verify(genreDaoImpl).findById(999L);
        verifyNoInteractions(bookDaoImpl);
    }

    @Test
    @DisplayName("Должен обновить существующую книгу")
    void shouldUpdateBook() {
        when(bookDaoImpl.findById(1L)).thenReturn(Optional.of(testBook));
        when(authorDaoImpl.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(genreDaoImpl.findById(1L)).thenReturn(Optional.of(testGenre));
        when(bookDaoImpl.save(any(Book.class))).thenReturn(testBook);

        Book result = bookServiceImpl.update(1L, "Updated Title", 1L, 1L);

        assertThat(result).isNotNull();
        verify(bookDaoImpl).findById(1L);
        verify(bookDaoImpl).save(any(Book.class));
    }

    @Test
    @DisplayName("Должен выбросить исключение при обновлении несуществующей книги")
    void shouldThrowWhenUpdatingNonExistentBook() {
        when(bookDaoImpl.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookServiceImpl.update(999L, "Title", 1L, 1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Книга с идентификатором");

        verify(bookDaoImpl).findById(999L);
        verifyNoInteractions(authorDaoImpl);
        verifyNoInteractions(genreDaoImpl);
    }

    @Test
    @DisplayName("Должен удалить книгу по ID")
    void shouldDeleteBookById() {
        bookServiceImpl.deleteById(1L);

        verify(bookDaoImpl).deleteById(1L);
    }

    @Test
    @DisplayName("Должен найти всех авторов")
    void shouldFindAllAuthors() {
        List<Author> expectedAuthors = Arrays.asList(testAuthor);
        when(authorDaoImpl.findAll()).thenReturn(expectedAuthors);

        List<Author> result = bookServiceImpl.findAllAuthors();

        assertThat(result).hasSize(1);
        verify(authorDaoImpl).findAll();
    }

    @Test
    @DisplayName("Должен найти все жанры")
    void shouldFindAllGenres() {
        List<Genre> expectedGenres = Arrays.asList(testGenre);
        when(genreDaoImpl.findAll()).thenReturn(expectedGenres);

        List<Genre> result = bookServiceImpl.findAllGenres();

        assertThat(result).hasSize(1);
        verify(genreDaoImpl).findAll();
    }

    @Test
    @DisplayName("Должен найти автора по ID")
    void shouldFindAuthorById() {
        when(authorDaoImpl.findById(1L)).thenReturn(Optional.of(testAuthor));

        Optional<Author> result = bookServiceImpl.findAuthorById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getFullName()).isEqualTo("Test Author");
        verify(authorDaoImpl).findById(1L);
    }

    @Test
    @DisplayName("Должен найти жанр по ID")
    void shouldFindGenreById() {
        when(genreDaoImpl.findById(1L)).thenReturn(Optional.of(testGenre));

        Optional<Genre> result = bookServiceImpl.findGenreById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Test Genre");
        verify(genreDaoImpl).findById(1L);
    }

    @Test
    @DisplayName("Должен обновить только название книги")
    void shouldUpdateOnlyTitle() {
        when(bookDaoImpl.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookDaoImpl.save(any(Book.class))).thenReturn(testBook);

        Book result = bookServiceImpl.update(1L, "New Title", null, null);

        assertThat(result).isNotNull();
        verify(bookDaoImpl).findById(1L);
        verify(bookDaoImpl).save(any(Book.class));
        verifyNoInteractions(authorDaoImpl);
        verifyNoInteractions(genreDaoImpl);
    }

    @Test
    @DisplayName("Должен обновить только автора книги")
    void shouldUpdateOnlyAuthor() {
        Author newAuthor = new Author(2L, "New Author");
        when(bookDaoImpl.findById(1L)).thenReturn(Optional.of(testBook));
        when(authorDaoImpl.findById(2L)).thenReturn(Optional.of(newAuthor));
        when(bookDaoImpl.save(any(Book.class))).thenReturn(testBook);

        Book result = bookServiceImpl.update(1L, null, 2L, null);

        assertThat(result).isNotNull();
        verify(bookDaoImpl).findById(1L);
        verify(authorDaoImpl).findById(2L);
        verify(bookDaoImpl).save(any(Book.class));
        verifyNoInteractions(genreDaoImpl);
    }

    @Test
    @DisplayName("Должен обновить только жанр книги")
    void shouldUpdateOnlyGenre() {
        Genre newGenre = new Genre(2L, "New Genre");
        when(bookDaoImpl.findById(1L)).thenReturn(Optional.of(testBook));
        when(genreDaoImpl.findById(2L)).thenReturn(Optional.of(newGenre));
        when(bookDaoImpl.save(any(Book.class))).thenReturn(testBook);

        Book result = bookServiceImpl.update(1L, null, null, 2L);

        assertThat(result).isNotNull();
        verify(bookDaoImpl).findById(1L);
        verify(genreDaoImpl).findById(2L);
        verify(bookDaoImpl).save(any(Book.class));
        verifyNoInteractions(authorDaoImpl);
    }

}
