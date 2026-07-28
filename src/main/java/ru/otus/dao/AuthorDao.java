package ru.otus.dao;

import ru.otus.domain.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorDao {

    public List<Author> findAll();

    public Optional<Author> findById(Long id);

    public Author save(Author author);

    public void deleteById(Long id);
}
