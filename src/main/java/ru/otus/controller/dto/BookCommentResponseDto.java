package ru.otus.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookCommentResponseDto {
    private Long commentId;
    private Long bookId;
    private String comment;
}
