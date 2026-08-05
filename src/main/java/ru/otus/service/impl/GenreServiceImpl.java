package ru.otus.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.otus.dao.GenreDao;
import ru.otus.domain.Genre;
import ru.otus.service.GenreService;

import java.util.List;
import java.util.Optional;

@Service
public class GenreServiceImpl implements GenreService {

    private final GenreDao genreDao;

    public GenreServiceImpl(GenreDao genreDao) {
        this.genreDao = genreDao;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Genre> findAll() {
        return genreDao.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Genre> findById(Long id) {
        return genreDao.findById(id);
    }
}
