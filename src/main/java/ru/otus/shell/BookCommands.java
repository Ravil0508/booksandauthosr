package ru.otus.shell;

import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;
import ru.otus.dao.dto.BookDto;
import ru.otus.domain.Author;
import ru.otus.domain.Book;
import ru.otus.domain.BookComment;
import ru.otus.domain.Genre;
import ru.otus.service.AuthorService;
import ru.otus.service.BookCommentService;
import ru.otus.service.BookService;
import ru.otus.service.GenreService;

import java.util.List;

@ShellComponent
public class BookCommands {

    private final BookService bookService;
    private final AuthorService authorService;
    private final GenreService genreService;
    private final BookCommentService bookCommentService;

    public BookCommands(BookService bookService, AuthorService authorService, GenreService genreService, BookCommentService bookCommentService) {
        this.bookService = bookService;
        this.authorService = authorService;
        this.genreService = genreService;
        this.bookCommentService = bookCommentService;
    }

    @ShellMethod(value = "List all books", key = "list-books")
    public String listBooks() {
        List<BookDto> books = bookService.findAll();
        if (books.isEmpty()) {
            return "No books found";
        }

        StringBuilder result = new StringBuilder("Books:\n");
        for (BookDto book : books) {
            result.append(String.format("BookId: %d | Title: %s | Author: %s | Genre: %s\n",
                    book.getBookId(),
                    book.getTitle(),
                    book.getAuthorName(),
                    book.getGenreName()));
        }
        return result.toString();
    }

    @ShellMethod(value = "Get book by id", key = "get-book")
    public String getBook(@ShellOption Long id) {
        return bookService.findById(id)
                .map(book -> String.format("BookId: %d | Title: %s | Author: %s | Genre: %s",
                        book.getBookId(),
                        book.getTitle(),
                        book.getAuthorName(),
                        book.getGenreName()))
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
        List<Author> authors = authorService.findAll();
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
        return authorService.findById(id)
                .map(author -> String.format("AuthorId: %d | Name: %s", author.getAuthorId(), author.getFullName()))
                .orElse("Автор с идентификатором: " + id + " не найден.");
    }

    @ShellMethod(value = "List all genres", key = "list-genres")
    public String listGenres() {
        List<Genre> genres = genreService.findAll();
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
        return genreService.findById(id)
                .map(genre -> String.format("GenreId: %d | Name: %s", genre.getGenreId(), genre.getName()))
                .orElse("Жанр с идентификатором: " + id + " не найден.");
    }

    @ShellMethod(value = "List all comments", key = "list-comments")
    public String listComments() {
        List<BookComment> comments = bookCommentService.findAll();
        if (comments.isEmpty()) {
            return "Комментарии не найдены";
        }

        StringBuilder result = new StringBuilder("Comments:\n");
        for (BookComment comment : comments) {
            result.append(String.format("CommentId: %d | BookId: %d | Comment: %s\n",
                    comment.getCommentId(),
                    comment.getBook().getBookId(),
                    comment.getComment()));
        }
        return result.toString();
    }

    @ShellMethod(value = "Get comment by id", key = "get-comment")
    public String getComment(@ShellOption Long id) {
        return bookCommentService.findById(id)
                .map(comment -> String.format("CommentId: %d | BookId: %d | Comment: %s",
                        comment.getCommentId(),
                        comment.getBook().getBookId(),
                        comment.getComment()))
                .orElse("Комментарий с идентификатором: " + id + " не найден.");
    }

    @ShellMethod(value = "List comments by book id", key = "list-book-comments")
    public String listBookComments(@ShellOption Long bookId) {
        try {
            List<BookComment> comments = bookService.findCommentsByBookId(bookId);
            if (comments.isEmpty()) {
                return "Комментарии для книги с идентификатором: " + bookId + " не найдены";
            }

            StringBuilder result = new StringBuilder("Comments for book " + bookId + ":\n");
            for (BookComment comment : comments) {
                result.append(String.format("CommentId: %d | Comment: %s\n",
                        comment.getCommentId(),
                        comment.getComment()));
            }
            return result.toString();
        } catch (IllegalArgumentException e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    @ShellMethod(value = "Create comment", key = "create-comment")
    public String createComment(
            @ShellOption({"--bookId"}) Long bookId,
            @ShellOption String comment) {
        try {
            BookComment bookComment = bookCommentService.create(bookId, comment);
            return "Комментарий создан с идентификатором: " + bookComment.getCommentId();
        } catch (IllegalArgumentException e) {
            return "Ошибка: " + e.getMessage();
        }
    }

    @ShellMethod(value = "Delete comment", key = "delete-comment")
    public String deleteComment(@ShellOption Long id) {
        bookCommentService.deleteById(id);
        return "Комментарий успешно удален.";
    }
}
