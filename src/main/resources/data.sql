INSERT INTO authors (full_name) VALUES ('Лев Толстой');
INSERT INTO authors (full_name) VALUES ('Федор Достоевский');
INSERT INTO authors (full_name) VALUES ('Александр Пушкин');

INSERT INTO genres (name) VALUES ('Роман');
INSERT INTO genres (name) VALUES ('Поэзия');
INSERT INTO genres (name) VALUES ('Драма');

INSERT INTO books (title, author_id, genre_id) VALUES ('Война и мир', 1, 1);
INSERT INTO books (title, author_id, genre_id) VALUES ('Преступление и наказание', 2, 1);
INSERT INTO books (title, author_id, genre_id) VALUES ('Евгений Онегин', 3, 2);
