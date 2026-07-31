package ru.otus.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.dao.BookCommentRepository;
import ru.otus.dao.BookRepository;
import ru.otus.domain.Book;
import ru.otus.domain.BookComment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("BookCommentService Tests")
class BookCommentServiceImplTest {

    @Mock
    private BookCommentRepository bookCommentRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookCommentServiceImpl bookCommentServiceImpl;

    private BookComment testComment;
    private Book testBook;

    @BeforeEach
    void setUp() {
        testComment = new BookComment(1L, 1L, "Отличная книга!");
        testBook = new Book(1L, "Война и мир", 1L, 1L);
    }

    @Test
    @DisplayName("Должен найти все комментарии")
    void shouldFindAllComments() {
        List<BookComment> expectedComments = Arrays.asList(testComment);
        when(bookCommentRepository.findAll()).thenReturn(expectedComments);

        List<BookComment> result = bookCommentServiceImpl.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getComment()).isEqualTo("Отличная книга!");
        verify(bookCommentRepository).findAll();
    }

    @Test
    @DisplayName("Должен найти комментарий по ID")
    void shouldFindCommentById() {
        when(bookCommentRepository.findById(1L)).thenReturn(Optional.of(testComment));

        Optional<BookComment> result = bookCommentServiceImpl.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getComment()).isEqualTo("Отличная книга!");
        verify(bookCommentRepository).findById(1L);
    }

    @Test
    @DisplayName("Должен вернуть пустой Optional если комментарий не найден")
    void shouldReturnEmptyWhenCommentNotFound() {
        when(bookCommentRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<BookComment> result = bookCommentServiceImpl.findById(999L);

        assertThat(result).isEmpty();
        verify(bookCommentRepository).findById(999L);
    }

    @Test
    @DisplayName("Должен найти комментарии по bookId")
    void shouldFindCommentsByBookId() {
        List<BookComment> expectedComments = Arrays.asList(testComment);
        when(bookCommentRepository.findByBookId(1L)).thenReturn(expectedComments);

        List<BookComment> result = bookCommentServiceImpl.findByBookId(1L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getBookId()).isEqualTo(1L);
        verify(bookCommentRepository).findByBookId(1L);
    }

    @Test
    @DisplayName("Должен вернуть пустой список если комментариев для книги нет")
    void shouldReturnEmptyListWhenNoCommentsForBook() {
        when(bookCommentRepository.findByBookId(999L)).thenReturn(Collections.emptyList());

        List<BookComment> result = bookCommentServiceImpl.findByBookId(999L);

        assertThat(result).isEmpty();
        verify(bookCommentRepository).findByBookId(999L);
    }

    @Test
    @DisplayName("Должен создать новый комментарий")
    void shouldCreateComment() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookCommentRepository.save(any(BookComment.class))).thenReturn(testComment);

        BookComment result = bookCommentServiceImpl.create(1L, "Отличная книга!");

        assertThat(result).isNotNull();
        assertThat(result.getComment()).isEqualTo("Отличная книга!");
        verify(bookRepository).findById(1L);
        verify(bookCommentRepository).save(any(BookComment.class));
    }

    @Test
    @DisplayName("Должен выбросить исключение при создании комментария для несуществующей книги")
    void shouldThrowExceptionWhenBookNotFoundOnCreate() {
        when(bookRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookCommentServiceImpl.create(999L, "Комментарий"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("не найдена");

        verify(bookRepository).findById(999L);
        verify(bookCommentRepository, org.mockito.Mockito.never()).save(any(BookComment.class));
    }

    @Test
    @DisplayName("Должен удалить комментарий по ID")
    void shouldDeleteCommentById() {
        bookCommentServiceImpl.deleteById(1L);

        verify(bookCommentRepository).deleteById(1L);
    }
}
