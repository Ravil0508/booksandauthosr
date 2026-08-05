DROP TABLE IF EXISTS bookcomments;
DROP TABLE IF EXISTS books;
DROP TABLE IF EXISTS authors;
DROP TABLE IF EXISTS genres;

CREATE TABLE authors (
    authorid BIGINT AUTO_INCREMENT PRIMARY KEY,
    fullname VARCHAR(255) NOT NULL
);

CREATE TABLE genres (
    genreid BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE books (
    bookid BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    authorid BIGINT NOT NULL,
    genreid BIGINT NOT NULL,
    FOREIGN KEY (authorid) REFERENCES authors(authorid),
    FOREIGN KEY (genreid) REFERENCES genres(genreid)
);

CREATE TABLE bookcomments (
    commentid BIGINT AUTO_INCREMENT PRIMARY KEY,
    bookid BIGINT NOT NULL,
    comment TEXT NOT NULL,
    FOREIGN KEY (bookid) REFERENCES books(bookid)
);
