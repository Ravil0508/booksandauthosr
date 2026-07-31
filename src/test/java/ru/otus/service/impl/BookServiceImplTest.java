package ru.otus.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.dao.BookRepository;
import ru.otus.dao.dto.BookDto;
import ru.otus.domain.Book;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BookService Tests")
class BookServiceImplTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookServiceImpl;

    private Book testBook;

    @BeforeEach
    void setUp() {
        testBook = new Book(1L, "Война и мир", 1L, 1L);
    }

    @Test
    @DisplayName("Должен найти все книги")
    void shouldFindAllBooksBooks() {
        BookDto bookDto = mock(BookDto.class);
        when(bookDto.getTitle()).thenReturn("Война и мир");
        List<BookDto> expectedBooks = Arrays.asList(bookDto);
        when(bookRepository.findAllBooks()).thenReturn(expectedBooks);

        List<BookDto> result = bookServiceImpl.findAllBooks();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Война и мир");
        verify(bookRepository).findAllBooks();
    }

    @Test
    @DisplayName("Должен вернуть пустой список если книг нет")
    void shouldReturnEmptyListWhenNoBooks() {
        when(bookRepository.findAllBooks()).thenReturn(Collections.emptyList());

        List<BookDto> result = bookServiceImpl.findAllBooks();

        assertThat(result).isEmpty();
        verify(bookRepository).findAllBooks();
    }

    @Test
    @DisplayName("Должен найти книгу по ID")
    void shouldFindBookById() {
        BookDto bookDto = mock(BookDto.class);
        when(bookDto.getTitle()).thenReturn("Война и мир");
        when(bookRepository.findBookById(1L)).thenReturn(Optional.of(bookDto));

        Optional<BookDto> result = bookServiceImpl.findBookById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Война и мир");
        verify(bookRepository).findBookById(1L);
    }

    @Test
    @DisplayName("Должен вернуть пустой Optional если книга не найдена")
    void shouldReturnEmptyWhenBookNotFound() {
        when(bookRepository.findBookById(999L)).thenReturn(Optional.empty());

        Optional<BookDto> result = bookServiceImpl.findBookById(999L);

        assertThat(result).isEmpty();
        verify(bookRepository).findBookById(999L);
    }

    @Test
    @DisplayName("Должен создать новую книгу")
    void shouldCreateBook() {
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);

        Book result = bookServiceImpl.create("Война и мир", 1L, 1L);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Война и мир");
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    @DisplayName("Должен обновить существующую книгу")
    void shouldUpdateBook() {
        Book updatedBook = new Book(1L, "Updated Title", 2L, 2L);
        when(bookRepository.save(any(Book.class))).thenReturn(updatedBook);
        when(bookRepository.findById(anyLong())).thenReturn(Optional.of(updatedBook));

        Book result = bookServiceImpl.update(1L, "Updated Title", 2L, 2L);

        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Updated Title");
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    @DisplayName("Должен удалить книгу по ID")
    void shouldDeleteBookById() {
        bookServiceImpl.deleteById(1L);

        verify(bookRepository).deleteById(1L);
    }
}
