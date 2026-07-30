package ru.otus.dao.jdbc;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import ru.otus.dao.GenreDao;
import ru.otus.domain.Genre;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class GenreDaoImpl implements GenreDao {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public GenreDaoImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Genre> findAll() {
        return jdbcTemplate.query("SELECT genre_id, name FROM genres", new GenreRowMapper());
    }

    public Optional<Genre> findById(Long id) {
        List<Genre> genres = jdbcTemplate.query(
                "SELECT genre_id, name FROM genres WHERE genre_id = :id",
                Map.of("id", id),
                new GenreRowMapper()
        );
        return genres.isEmpty() ? Optional.empty() : Optional.of(genres.get(0));
    }

    public Genre save(Genre genre) {
        if (genre.getGenreId() == null) {
            return insert(genre);
        }
        update(genre);
        return genre;
    }

    private Genre insert(Genre genre) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name", genre.getName());

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update("INSERT INTO genres (name) VALUES (:name)", params, keyHolder);

        genre.setGenreId(keyHolder.getKey().longValue());
        return genre;
    }

    private void update(Genre genre) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", genre.getGenreId())
                .addValue("name", genre.getName());

        jdbcTemplate.update("UPDATE genres SET name = :name WHERE genre_id = :id", params);
    }

    public void deleteById(Long id) {
        jdbcTemplate.update("DELETE FROM genres WHERE genre_id = :id", Map.of("id", id));
    }

    private static class GenreRowMapper implements RowMapper<Genre> {
        @Override
        public Genre mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Genre(
                    rs.getLong("genre_id"),
                    rs.getString("name")
            );
        }
    }
}
