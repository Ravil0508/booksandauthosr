package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import ru.otus.dao.dto.BookDto;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Репозиторий для работы с книгами")
@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @DisplayName("должен загрузить все книги")
    @Test
    void shouldReturnAllBooksViaDtoProjection() {
        List<BookDto> books = bookRepository.findAllBooks();

        assertThat(books).isNotNull().hasSize(3)
                .allMatch(b -> b.getBookId() != null)
                .allMatch(b -> b.getTitle() != null)
                .allMatch(b -> b.getAuthorName() != null)
                .allMatch(b -> b.getGenreName() != null);

        BookDto firstBook = books.get(0);
        assertThat(firstBook.getTitle()).isEqualTo("Война и мир");
        assertThat(firstBook.getAuthorName()).isEqualTo("Лев Толстой");
        assertThat(firstBook.getGenreName()).isEqualTo("Роман");
    }

    @DisplayName("должен загрузить книгу по id")
    @Test
    void shouldReturnBookByIdViaDtoProjection() {
        Optional<BookDto> book = bookRepository.findBookById(1L);

        assertThat(book).isPresent();
        assertThat(book.get().getTitle()).isEqualTo("Война и мир");
        assertThat(book.get().getAuthorName()).isEqualTo("Лев Толстой");
        assertThat(book.get().getGenreName()).isEqualTo("Роман");
    }

    @DisplayName("должен вернуть пустой Optional при поиске несуществующей книги по id")
    @Test
    void shouldReturnEmptyOptionalWhenBookNotFound() {
        Optional<BookDto> book = bookRepository.findBookById(999L);

        assertThat(book).isEmpty();
    }
}