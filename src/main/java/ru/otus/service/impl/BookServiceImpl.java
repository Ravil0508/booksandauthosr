package ru.otus.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.otus.dao.BookRepository;
import ru.otus.dao.dto.BookDto;
import ru.otus.domain.Book;
import ru.otus.service.BookService;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<BookDto> findAllBooks() {
        return bookRepository.findAllBooks();
    }

    @Transactional(readOnly = true)
    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<BookDto> findBookById(Long id) {
        return bookRepository.findBookById(id);
    }

    @Transactional
    @Override
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Transactional
    @Override
    public Book create(String title, Long authorId, Long genreId) {
        return bookRepository.save(new Book(null, title, authorId, genreId));
    }

    @Transactional
    @Override
    public Book update(Long id, String title, Long authorId, Long genreId) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Книга с идентификатором " + id + " не найдена"));
        if (title != null) {
            book.setTitle(title);
        }
        if (authorId != null) {
            book.setAuthorId(authorId);
        }
        if (genreId != null) {
            book.setGenreId(genreId);
        }
        return bookRepository.save(book);
    }

    @Transactional
    @Override
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }
}
