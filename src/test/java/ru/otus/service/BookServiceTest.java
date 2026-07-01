package ru.otus.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.dao.AuthorDao;
import ru.otus.dao.BookDao;
import ru.otus.dao.GenreDao;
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
class BookServiceTest {

    @Mock
    private BookDao bookDao;

    @Mock
    private AuthorDao authorDao;

    @Mock
    private GenreDao genreDao;

    @InjectMocks
    private BookService bookService;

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
        when(bookDao.findAll()).thenReturn(expectedBooks);

        List<Book> result = bookService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Test Book");
        verify(bookDao).findAll();
    }

    @Test
    @DisplayName("Должен найти книгу по ID")
    void shouldFindBookById() {
        when(bookDao.findById(1L)).thenReturn(Optional.of(testBook));

        Optional<Book> result = bookService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Test Book");
        verify(bookDao).findById(1L);
    }

    @Test
    @DisplayName("Должен создать новую книгу")
    void shouldCreateBook() {
        when(authorDao.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(genreDao.findById(1L)).thenReturn(Optional.of(testGenre));
        when(bookDao.save(any(Book.class))).thenReturn(testBook);

        Book result = bookService.create("Test Book", 1L, 1L);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Test Book");
        verify(authorDao).findById(1L);
        verify(genreDao).findById(1L);
        verify(bookDao).save(any(Book.class));
    }

    @Test
    @DisplayName("Должен выбросить исключение при создании книги с несуществующим автором")
    void shouldThrowWhenCreatingBookWithNonExistentAuthor() {
        when(authorDao.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.create("Test Book", 999L, 1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Автор с идентификатором");

        verify(authorDao).findById(999L);
        verifyNoInteractions(genreDao);
        verifyNoInteractions(bookDao);
    }

    @Test
    @DisplayName("Должен выбросить исключение при создании книги с несуществующим жанром")
    void shouldThrowWhenCreatingBookWithNonExistentGenre() {
        when(authorDao.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(genreDao.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.create("Test Book", 1L, 999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Жанр с идентификатором");

        verify(authorDao).findById(1L);
        verify(genreDao).findById(999L);
        verifyNoInteractions(bookDao);
    }

    @Test
    @DisplayName("Должен обновить существующую книгу")
    void shouldUpdateBook() {
        when(bookDao.findById(1L)).thenReturn(Optional.of(testBook));
        when(authorDao.findById(1L)).thenReturn(Optional.of(testAuthor));
        when(genreDao.findById(1L)).thenReturn(Optional.of(testGenre));
        when(bookDao.save(any(Book.class))).thenReturn(testBook);

        Book result = bookService.update(1L, "Updated Title", 1L, 1L);

        assertThat(result).isNotNull();
        verify(bookDao).findById(1L);
        verify(bookDao).save(any(Book.class));
    }

    @Test
    @DisplayName("Должен выбросить исключение при обновлении несуществующей книги")
    void shouldThrowWhenUpdatingNonExistentBook() {
        when(bookDao.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.update(999L, "Title", 1L, 1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Книга с идентификатором");

        verify(bookDao).findById(999L);
        verifyNoInteractions(authorDao);
        verifyNoInteractions(genreDao);
    }

    @Test
    @DisplayName("Должен удалить книгу по ID")
    void shouldDeleteBookById() {
        bookService.deleteById(1L);

        verify(bookDao).deleteById(1L);
    }

    @Test
    @DisplayName("Должен найти всех авторов")
    void shouldFindAllAuthors() {
        List<Author> expectedAuthors = Arrays.asList(testAuthor);
        when(authorDao.findAll()).thenReturn(expectedAuthors);

        List<Author> result = bookService.findAllAuthors();

        assertThat(result).hasSize(1);
        verify(authorDao).findAll();
    }

    @Test
    @DisplayName("Должен найти все жанры")
    void shouldFindAllGenres() {
        List<Genre> expectedGenres = Arrays.asList(testGenre);
        when(genreDao.findAll()).thenReturn(expectedGenres);

        List<Genre> result = bookService.findAllGenres();

        assertThat(result).hasSize(1);
        verify(genreDao).findAll();
    }

    @Test
    @DisplayName("Должен найти автора по ID")
    void shouldFindAuthorById() {
        when(authorDao.findById(1L)).thenReturn(Optional.of(testAuthor));

        Optional<Author> result = bookService.findAuthorById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getFullName()).isEqualTo("Test Author");
        verify(authorDao).findById(1L);
    }

    @Test
    @DisplayName("Должен найти жанр по ID")
    void shouldFindGenreById() {
        when(genreDao.findById(1L)).thenReturn(Optional.of(testGenre));

        Optional<Genre> result = bookService.findGenreById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Test Genre");
        verify(genreDao).findById(1L);
    }

    @Test
    @DisplayName("Должен обновить только название книги")
    void shouldUpdateOnlyTitle() {
        when(bookDao.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookDao.save(any(Book.class))).thenReturn(testBook);

        Book result = bookService.update(1L, "New Title", null, null);

        assertThat(result).isNotNull();
        verify(bookDao).findById(1L);
        verify(bookDao).save(any(Book.class));
        verifyNoInteractions(authorDao);
        verifyNoInteractions(genreDao);
    }

    @Test
    @DisplayName("Должен обновить только автора книги")
    void shouldUpdateOnlyAuthor() {
        Author newAuthor = new Author(2L, "New Author");
        when(bookDao.findById(1L)).thenReturn(Optional.of(testBook));
        when(authorDao.findById(2L)).thenReturn(Optional.of(newAuthor));
        when(bookDao.save(any(Book.class))).thenReturn(testBook);

        Book result = bookService.update(1L, null, 2L, null);

        assertThat(result).isNotNull();
        verify(bookDao).findById(1L);
        verify(authorDao).findById(2L);
        verify(bookDao).save(any(Book.class));
        verifyNoInteractions(genreDao);
    }

    @Test
    @DisplayName("Должен обновить только жанр книги")
    void shouldUpdateOnlyGenre() {
        Genre newGenre = new Genre(2L, "New Genre");
        when(bookDao.findById(1L)).thenReturn(Optional.of(testBook));
        when(genreDao.findById(2L)).thenReturn(Optional.of(newGenre));
        when(bookDao.save(any(Book.class))).thenReturn(testBook);

        Book result = bookService.update(1L, null, null, 2L);

        assertThat(result).isNotNull();
        verify(bookDao).findById(1L);
        verify(genreDao).findById(2L);
        verify(bookDao).save(any(Book.class));
        verifyNoInteractions(authorDao);
    }

}
