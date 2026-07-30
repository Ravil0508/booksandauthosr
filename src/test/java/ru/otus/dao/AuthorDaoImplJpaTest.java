package ru.otus.dao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import ru.otus.dao.jpa.AuthorDaoImplJpa;
import ru.otus.domain.Author;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Dao для работы с авторами (JPA)")
@DataJpaTest
@Import(AuthorDaoImplJpa.class)
class AuthorDaoImplJpaTest {

    @Autowired
    private AuthorDaoImplJpa authorDao;

    @Autowired
    private TestEntityManager em;

    @DisplayName("должен загрузить всех авторов")
    @Test
    void shouldReturnCorrectAuthorsList() {
        List<Author> authors = authorDao.findAll();
        assertThat(authors).isNotNull().hasSize(3)
                .allMatch(a -> a.getAuthorId() != null)
                .allMatch(a -> a.getFullName() != null);
    }

    @DisplayName("должен загрузить автора по id")
    @Test
    void shouldReturnCorrectAuthorById() {
        Optional<Author> author = authorDao.findById(1L);
        assertThat(author).isPresent()
                .get()
                .matches(a -> a.getFullName().equals("Лев Толстой"));
    }

    @DisplayName("должен сохранить нового автора")
    @Test
    void shouldSaveNewAuthor() {
        Author newAuthor = new Author(null, "Иван Тургенев");
        Author savedAuthor = authorDao.save(newAuthor);
        
        assertThat(savedAuthor.getAuthorId()).isNotNull();
        
        Author actualAuthor = em.find(Author.class, savedAuthor.getAuthorId());
        assertThat(actualAuthor).isNotNull()
                .matches(a -> a.getFullName().equals("Иван Тургенев"));
    }

    @DisplayName("должен обновить существующего автора")
    @Test
    void shouldUpdateExistingAuthor() {
        Author author = em.find(Author.class, 1L);
        author.setFullName("Лев Николаевич Толстой");
        
        authorDao.save(author);
        em.flush();
        em.clear();
        
        Author updatedAuthor = em.find(Author.class, 1L);
        assertThat(updatedAuthor.getFullName()).isEqualTo("Лев Николаевич Толстой");
    }

    @DisplayName("должен удалить автора по id")
    @Test
    void shouldDeleteAuthorById() {
        Author author = em.find(Author.class, 1L);
        assertThat(author).isNotNull();
        
        authorDao.deleteById(1L);
        
        Author deletedAuthor = em.find(Author.class, 1L);
        assertThat(deletedAuthor).isNull();
    }
}
