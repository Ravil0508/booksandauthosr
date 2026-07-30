package ru.otus.dao.jpa;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import ru.otus.dao.BookCommentDao;
import ru.otus.domain.BookComment;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Primary
@Repository
public class BookCommentDaoImplJpa implements BookCommentDao {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<BookComment> findAll() {
        return em.createQuery("select c from BookComment c", BookComment.class).getResultList();
    }

    @Override
    public Optional<BookComment> findById(Long id) {
        return Optional.ofNullable(em.find(BookComment.class, id));
    }

    @Override
    public List<BookComment> findByBookId(Long bookId) {
        return em.createQuery("select c from BookComment c where c.bookId = :bookId", BookComment.class)
                .setParameter("bookId", bookId)
                .getResultList();
    }

    @Override
    public BookComment save(BookComment comment) {
        if (comment.getCommentId() == null) {
            em.persist(comment);
            return comment;
        }
        return em.merge(comment);
    }

    @Override
    public void deleteById(Long id) {
        BookComment comment = em.find(BookComment.class, id);
        if (comment != null) {
            em.remove(comment);
        }
    }
}
