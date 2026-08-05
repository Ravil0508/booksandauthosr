package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import ru.otus.dao.jpa.BookCommentDaoImplJpa;
import ru.otus.domain.Book;
import ru.otus.domain.BookComment;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Dao для работы с комментариями к книгам (JPA)")
@DataJpaTest
@Import(BookCommentDaoImplJpa.class)
class BookCommentDaoImplJpaTest {

    @Autowired
    private BookCommentDaoImplJpa commentDao;

    @Autowired
    private TestEntityManager em;

    private Book book1;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        book1 = em.find(Book.class, 1L);
    }

    @DisplayName("должен загрузить все комментарии")
    @Test
    void shouldReturnCorrectCommentsList() {
        BookComment comment1 = new BookComment(null, book1, "Отличная книга!");
        BookComment comment2 = new BookComment(null, book1, "Очень понравилась");
        em.persist(comment1);
        em.persist(comment2);
        em.flush();
        
        List<BookComment> comments = commentDao.findAll();
        assertThat(comments).isNotNull().hasSize(2)
                .allMatch(c -> c.getCommentId() != null)
                .allMatch(c -> c.getComment() != null);
    }

    @DisplayName("должен загрузить комментарий по id")
    @Test
    void shouldReturnCorrectCommentById() {
        BookComment comment = new BookComment(null, book1, "Тестовый комментарий");
        em.persist(comment);
        em.flush();
        
        Optional<BookComment> foundComment = commentDao.findById(comment.getCommentId());
        assertThat(foundComment).isPresent()
                .get()
                .matches(c -> c.getComment().equals("Тестовый комментарий"));
    }

    @DisplayName("должен сохранить новый комментарий")
    @Test
    void shouldSaveNewComment() {
        BookComment newComment = new BookComment(null, book1, "Новый комментарий");
        BookComment savedComment = commentDao.save(newComment);
        
        assertThat(savedComment.getCommentId()).isNotNull();
        
        BookComment actualComment = em.find(BookComment.class, savedComment.getCommentId());
        assertThat(actualComment).isNotNull()
                .matches(c -> c.getComment().equals("Новый комментарий"))
                .matches(c -> c.getBook().getBookId().equals(1L));
    }

    @DisplayName("должен обновить существующий комментарий")
    @Test
    void shouldUpdateExistingComment() {
        BookComment comment = new BookComment(null, book1, "Исходный комментарий");
        em.persist(comment);
        em.flush();
        
        comment.setComment("Обновленный комментарий");
        commentDao.save(comment);
        em.flush();
        em.clear();
        
        BookComment updatedComment = em.find(BookComment.class, comment.getCommentId());
        assertThat(updatedComment.getComment()).isEqualTo("Обновленный комментарий");
    }

    @DisplayName("должен удалить комментарий по id")
    @Test
    void shouldDeleteCommentById() {
        BookComment comment = new BookComment(null, book1, "Удаляемый комментарий");
        em.persist(comment);
        em.flush();
        
        Long commentId = comment.getCommentId();
        assertThat(em.find(BookComment.class, commentId)).isNotNull();
        
        commentDao.deleteById(commentId);
        em.flush();
        em.clear();
        
        BookComment deletedComment = em.find(BookComment.class, commentId);
        assertThat(deletedComment).isNull();
    }
}
