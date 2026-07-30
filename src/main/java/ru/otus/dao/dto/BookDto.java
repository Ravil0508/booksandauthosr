package ru.otus.dao.dto;

public interface BookDto {
    Long getBookId();

    String getTitle();

    Long getAuthorId();

    Long getGenreId();

    String getAuthorName();

    String getGenreName();
}
