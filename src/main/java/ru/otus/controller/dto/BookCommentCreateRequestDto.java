package ru.otus.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookCommentCreateRequestDto {

    @NotNull(message = "Идентификатор книги обязателен")
    private Long bookId;

    @NotBlank(message = "Текст комментария не должен быть пустым")
    private String comment;
}
