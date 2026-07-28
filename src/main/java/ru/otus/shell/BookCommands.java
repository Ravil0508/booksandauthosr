package ru.otus.shell;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.Genre;
import ru.otus.service.BookService;
import ru.otus.service.BookServiceImpl;

import java.util.List;

@ShellComponent
public class BookCommands {

    private final BookService bookService;

    public BookCommands(BookServiceImpl bookService) {
        this.bookService = bookService;
    }

    @ShellMethod(value = "List all books", key = "list-books")
    public String listBooks() {
        List<Book> books = bookService.findAll();
        if (books.isEmpty()) {
            return "No books found";
        }

        StringBuilder result = new StringBuilder("Books:\n");
        for (Book book : books) {
            result.append(String.format("BookId: %d | Title: %s | Author: %s | Genre: %s\n",
                    book.getBookId(),
                    book.getTitle(),
                    book.getAuthor().getFullName(),
                    book.getGenre().getName()));
        }
        return result.toString();
    }

    @ShellMethod(value = "Get book by id", key = "get-book")
    public String getBook(@ShellOption Long id) {
        return bookService.findById(id)
                .map(book -> String.format("BookId: %d | Title: %s | Author: %s | Genre: %s",
                        book.getBookId(),
                        book.getTitle(),
                        book.getAuthor().getFullName(),
                        book.getGenre().getName()))
                .orElse("Книга с идентификатором: " + id + " не найдена.");
    }

    @ShellMethod(value = "Create book", key = "create-book")
    public String createBook(
            @ShellOption String title,
            @ShellOption({"--authorId"}) Long authorId,
            @ShellOption({"--genreId"}) Long genreId) {
        try {
            Book book = bookService.create(title, authorId, genreId);
            return "Книга создана с идентификатором: " + book.getBookId();
        } catch (IllegalArgumentException e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    @ShellMethod(value = "Update book", key = "update-book")
    public String updateBook(
            @ShellOption Long id,
            @ShellOption(defaultValue = ShellOption.NULL) String title,
            @ShellOption(value = "--authorId", defaultValue = ShellOption.NULL) Long authorId,
            @ShellOption(value = "--genreId", defaultValue = ShellOption.NULL) Long genreId) {
        try {
            bookService.update(id, title, authorId, genreId);
            return "Книга успешно измененена.";
        } catch (IllegalArgumentException e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    @ShellMethod(value = "Delete book", key = "delete-book")
    public String deleteBook(@ShellOption Long id) {
        bookService.deleteById(id);
        return "Книга успешно удалена.";
    }

    @ShellMethod(value = "List all authors", key = "list-authors")
    public String listAuthors() {
        List<Author> authors = bookService.findAllAuthors();
        if (authors.isEmpty()) {
            return "Авторы не найдены";
        }

        StringBuilder result = new StringBuilder("Authors:\n");
        for (Author author : authors) {
            result.append(String.format("AuthorId: %d | Name: %s\n", author.getAuthorId(), author.getFullName()));
        }
        return result.toString();
    }

    @ShellMethod(value = "Get author by id", key = "get-author")
    public String getAuthor(@ShellOption Long id) {
        return bookService.findAuthorById(id)
                .map(author -> String.format("AuthorId: %d | Name: %s", author.getAuthorId(), author.getFullName()))
                .orElse("Автор с идентификатором: " + id + " не найден.");
    }

    @ShellMethod(value = "List all genres", key = "list-genres")
    public String listGenres() {
        List<Genre> genres = bookService.findAllGenres();
        if (genres.isEmpty()) {
            return "Жанры не найдены";
        }

        StringBuilder result = new StringBuilder("Genres:\n");
        for (Genre genre : genres) {
            result.append(String.format("GenreId: %d | Name: %s\n", genre.getGenreId(), genre.getName()));
        }
        return result.toString();
    }

    @ShellMethod(value = "Get genre by id", key = "get-genre")
    public String getGenre(@ShellOption Long id) {
        return bookService.findGenreById(id)
                .map(genre -> String.format("GenreId: %d | Name: %s", genre.getGenreId(), genre.getName()))
                .orElse("Жанр с идентификатором: " + id + " не найден.");
    }
}
