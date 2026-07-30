package ru.otus.dao.jdbc;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import ru.otus.dao.AuthorDao;
import ru.otus.domain.Author;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class AuthorDaoImpl implements AuthorDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public AuthorDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Author> findAll() {
        return jdbcTemplate.query("SELECT author_id, full_name FROM authors", new AuthorRowMapper());
    }

    public Optional<Author> findById(Long id) {
        List<Author> authors = jdbcTemplate.query(
                "SELECT author_id, full_name FROM authors WHERE author_id = :id",
                Map.of("id", id),
                new AuthorRowMapper()
        );
        return authors.isEmpty() ? Optional.empty() : Optional.of(authors.get(0));
    }

    public Author save(Author author) {
        if (author.getAuthorId() == null) {
            return insert(author);
        }
        update(author);
        return author;
    }

    private Author insert(Author author) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("full_name", author.getFullName());

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update("INSERT INTO authors (full_name) VALUES (:full_name)", params, keyHolder);

        author.setAuthorId(keyHolder.getKey().longValue());
        return author;
    }

    private void update(Author author) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", author.getAuthorId())
                .addValue("full_name", author.getFullName());

        jdbcTemplate.update("UPDATE authors SET full_name = :full_name WHERE author_id = :id", params);
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM authors WHERE author_id = :id", Map.of("id", id));
    }

    private static class AuthorRowMapper implements RowMapper<Author> {
        @Override
        public Author mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Author(
                    rs.getLong("author_id"),
                    rs.getString("full_name")
            );
        }
    }
}
