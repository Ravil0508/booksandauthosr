package ru.otus.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bookid")
    private Long bookId;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "authorid", nullable = false)
    @Fetch(FetchMode.SELECT)
    @BatchSize(size = 10)
    private Long authorId;

    @Column(name = "genreid", nullable = false)
    @Fetch(FetchMode.SELECT)
    @BatchSize(size = 10)
    private Long genreId;
}
