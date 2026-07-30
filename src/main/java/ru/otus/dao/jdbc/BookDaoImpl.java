package ru.otus.dao.jdbc;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import ru.otus.dao.BookDao;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.Genre;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class BookDaoImpl implements BookDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public BookDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Book> findAll() {
        String sql = "SELECT b.book_id, b.title, b.author_id, a.full_name, b.genre_id, g.name " +
                "FROM books b " +
                "JOIN authors a ON b.author_id = a.author_id " +
                "JOIN genres g ON b.genre_id = g.genre_id";
        return jdbcTemplate.query(sql, new BookRowMapper());
    }

    public Optional<Book> findById(Long id) {
        String sql = "SELECT b.book_id, b.title, b.author_id, a.full_name, b.genre_id, g.name " +
                "FROM books b " +
                "JOIN authors a ON b.author_id = a.author_id " +
                "JOIN genres g ON b.genre_id = g.genre_id " +
                "WHERE b.book_id = :id";
        List<Book> books = jdbcTemplate.query(sql, Map.of("id", id), new BookRowMapper());
        return books.isEmpty() ? Optional.empty() : Optional.of(books.get(0));
    }

    public Book save(Book book) {
        if (book.getBookId() == null) {
            return insert(book);
        }
        update(book);
        return book;
    }

    private Book insert(Book book) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("title", book.getTitle())
                .addValue("author_id", book.getAuthor().getAuthorId())
                .addValue("genre_id", book.getGenre().getGenreId());

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(
                "INSERT INTO books (title, author_id, genre_id) VALUES (:title, :author_id, :genre_id)",
                params,
                keyHolder
        );

        book.setBookId(keyHolder.getKey().longValue());
        return book;
    }

    private void update(Book book) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", book.getBookId())
                .addValue("title", book.getTitle())
                .addValue("author_id", book.getAuthor().getAuthorId())
                .addValue("genre_id", book.getGenre().getGenreId());

        jdbcTemplate.update(
                "UPDATE books SET title = :title, author_id = :author_id, genre_id = :genre_id WHERE book_id = :id",
                params
        );
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM books WHERE book_id = :id", Map.of("id", id));
    }

    private static class BookRowMapper implements RowMapper<Book> {
        @Override
        public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
            Author author = new Author(rs.getLong("author_id"), rs.getString("full_name"));
            Genre genre = new Genre(rs.getLong("genre_id"), rs.getString("name"));
            return new Book(
                    rs.getLong("book_id"),
                    rs.getString("title"),
                    author,
                    genre
            );
        }
    }
}
