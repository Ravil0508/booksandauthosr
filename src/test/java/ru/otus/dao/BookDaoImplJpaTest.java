package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import ru.otus.dao.jpa.BookDaoImplJpa;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.Genre;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Dao для работы с книгами (JPA)")
@DataJpaTest
@Import(BookDaoImplJpa.class)
class BookDaoImplJpaTest {

    @Autowired
    private BookDaoImplJpa bookDao;

    @Autowired
    private TestEntityManager em;

    @DisplayName("должен загрузить все книги")
    @Test
    void shouldReturnCorrectBooksList() {
        List<Book> books = bookDao.findAll();
        assertThat(books).isNotNull().hasSize(3)
                .allMatch(b -> b.getBookId() != null)
                .allMatch(b -> b.getTitle() != null);
    }

    @DisplayName("должен загрузить книгу по id")
    @Test
    void shouldReturnCorrectBookById() {
        Optional<Book> book = bookDao.findById(1L);
        assertThat(book).isPresent()
                .get()
                .matches(b -> b.getTitle().equals("Война и мир"));
    }

    @DisplayName("должен сохранить новую книгу")
    @Test
    void shouldSaveNewBook() {
        Author author = em.find(Author.class, 1L);
        Genre genre = em.find(Genre.class, 1L);
        Book newBook = new Book(null, "Анна Каренина", author, genre);
        
        Book savedBook = bookDao.save(newBook);
        
        assertThat(savedBook.getBookId()).isNotNull();
        
        Book actualBook = em.find(Book.class, savedBook.getBookId());
        assertThat(actualBook).isNotNull()
                .matches(b -> b.getTitle().equals("Анна Каренина"))
                .matches(b -> b.getAuthor().getAuthorId().equals(1L))
                .matches(b -> b.getGenre().getGenreId().equals(1L));
    }

    @DisplayName("должен обновить существующую книгу")
    @Test
    void shouldUpdateExistingBook() {
        Book book = em.find(Book.class, 1L);
        book.setTitle("Война и мир (новое издание)");
        
        bookDao.save(book);
        em.flush();
        em.clear();
        
        Book updatedBook = em.find(Book.class, 1L);
        assertThat(updatedBook.getTitle()).isEqualTo("Война и мир (новое издание)");
    }

    @DisplayName("должен удалить книгу по id")
    @Test
    void shouldDeleteBookById() {
        Book book = em.find(Book.class, 1L);
        assertThat(book).isNotNull();
        
        bookDao.deleteById(1L);
        em.flush();
        em.clear();
        
        Book deletedBook = em.find(Book.class, 1L);
        assertThat(deletedBook).isNull();
    }
}
