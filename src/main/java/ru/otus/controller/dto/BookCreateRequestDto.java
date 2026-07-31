package ru.otus.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookCreateRequestDto {

    @NotBlank(message = "Название книги не должно быть пустым")
    private String title;

    @NotNull(message = "Идентификатор автора обязателен")
    private Long authorId;

    @NotNull(message = "Идентификатор жанра обязателен")
    private Long genreId;
}
