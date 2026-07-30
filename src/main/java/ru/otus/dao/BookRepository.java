package ru.otus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.otus.dao.dto.BookDto;
import ru.otus.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    @Query(value = "SELECT b.bookid as bookId, " +
            "b.title as title, " +
            "b.authorid as authorId, " +
            "b.genreid as genreId,  " +
            "a.fullname as authorName, " +
            "g.name as genreName " +
            "FROM books b " +
            "left join authors a on a.authorid = b.authorid " +
            "left join genres g on g.genreid = b.genreid", nativeQuery = true)
    List<BookDto> findAllBooks();

    @Query(value = "SELECT b.bookid as bookId, " +
            "b.title as title, " +
            "b.authorid as authorId, " +
            "b.genreid as genreId,  " +
            "a.fullname as authorName, " +
            "g.name as genreName " +
            "FROM books b " +
            "left join authors a on a.authorid = b.authorid " +
            "left join genres g on g.genreid = b.genreid " +
            "where b.bookid = :id ", nativeQuery = true)
    Optional<BookDto> findBookById(
            @Param("id")Long id
    );
}
