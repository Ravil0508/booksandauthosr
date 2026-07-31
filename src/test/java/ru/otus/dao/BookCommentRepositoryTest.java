package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import ru.otus.domain.BookComment;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Репозиторий для работы с комментариями к книгам")
@DataJpaTest
class BookCommentRepositoryTest {

    @Autowired
    private BookCommentRepository bookCommentRepository;

    @Autowired
    private TestEntityManager em;

    @DisplayName("должен загрузить комментарии по bookId")
    @Test
    void shouldReturnCommentsByBookId() {
        BookComment comment1 = new BookComment(null, 1L, "Комментарий 1");
        BookComment comment2 = new BookComment(null, 1L, "Комментарий 2");
        BookComment comment3 = new BookComment(null, 2L, "Комментарий 3");
        em.persist(comment1);
        em.persist(comment2);
        em.persist(comment3);
        em.flush();

        List<BookComment> comments = bookCommentRepository.findByBookId(1L);

        assertThat(comments).isNotNull().hasSize(2)
                .allMatch(c -> c.getBookId().equals(1L));
    }

    @DisplayName("должен вернуть пустой список если комментариев для книги нет")
    @Test
    void shouldReturnEmptyListWhenNoCommentsForBook() {
        List<BookComment> comments = bookCommentRepository.findByBookId(999L);

        assertThat(comments).isEmpty();
    }
}