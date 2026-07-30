package ru.otus.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.otus.dao.BookCommentDao;
import ru.otus.dao.BookDao;
import ru.otus.domain.Book;
import ru.otus.domain.BookComment;
import ru.otus.domain.Author;
import ru.otus.domain.Genre;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BookCommentService Tests")
class BookCommentServiceImplTest {

    @Mock
    private BookCommentDao bookCommentDao;

    @Mock
    private BookDao bookDao;

    @InjectMocks
    private BookCommentServiceImpl bookCommentServiceImpl;

    private Book testBook;
    private BookComment testComment;

    @BeforeEach
    void setUp() {
        Author author = new Author(1L, "Лев Толстой");
        Genre genre = new Genre(1L, "Роман");
        testBook = new Book(1L, "Война и мир", author, genre);
        testComment = new BookComment(1L, 1L, "Отличная книга!");
    }

    @Test
    @DisplayName("Должен найти все комментарии")
    void shouldFindAllComments() {
        List<BookComment> expectedComments = Arrays.asList(testComment);
        when(bookCommentDao.findAll()).thenReturn(expectedComments);

        List<BookComment> result = bookCommentServiceImpl.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getComment()).isEqualTo("Отличная книга!");
        verify(bookCommentDao).findAll();
    }

    @Test
    @DisplayName("Должен найти комментарий по ID")
    void shouldFindCommentById() {
        when(bookCommentDao.findById(1L)).thenReturn(Optional.of(testComment));

        Optional<BookComment> result = bookCommentServiceImpl.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getComment()).isEqualTo("Отличная книга!");
        verify(bookCommentDao).findById(1L);
    }

    @Test
    @DisplayName("Должен найти комментарии по ID книги")
    void shouldFindCommentsByBookId() {
        List<BookComment> expectedComments = Arrays.asList(testComment);
        when(bookCommentDao.findByBookId(1L)).thenReturn(expectedComments);

        List<BookComment> result = bookCommentServiceImpl.findByBookId(1L);

        assertThat(result).hasSize(1);
        verify(bookCommentDao).findByBookId(1L);
    }

    @Test
    @DisplayName("Должен создать новый комментарий")
    void shouldCreateComment() {
        when(bookDao.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookCommentDao.save(any(BookComment.class))).thenReturn(testComment);

        BookComment result = bookCommentServiceImpl.create(1L, "Отличная книга!");

        assertThat(result).isNotNull();
        assertThat(result.getComment()).isEqualTo("Отличная книга!");
        verify(bookDao).findById(1L);
        verify(bookCommentDao).save(any(BookComment.class));
    }

    @Test
    @DisplayName("Должен выбросить исключение при создании комментария для несуществующей книги")
    void shouldThrowWhenCreatingCommentForNonExistentBook() {
        when(bookDao.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookCommentServiceImpl.create(999L, "Тест"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Книга с идентификатором");

        verify(bookDao).findById(999L);
        verifyNoInteractions(bookCommentDao);
    }

    @Test
    @DisplayName("Должен удалить комментарий по ID")
    void shouldDeleteCommentById() {
        bookCommentServiceImpl.deleteById(1L);

        verify(bookCommentDao).deleteById(1L);
    }
}
