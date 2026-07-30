INSERT INTO authors (fullname) VALUES ('Лев Толстой');
INSERT INTO authors (fullname) VALUES ('Федор Достоевский');
INSERT INTO authors (fullname) VALUES ('Александр Пушкин');

INSERT INTO genres (name) VALUES ('Роман');
INSERT INTO genres (name) VALUES ('Поэзия');
INSERT INTO genres (name) VALUES ('Драма');

INSERT INTO books (title, authorid, genreid) VALUES ('Война и мир', 1, 1);
INSERT INTO books (title, authorid, genreid) VALUES ('Преступление и наказание', 2, 1);
INSERT INTO books (title, authorid, genreid) VALUES ('Евгений Онегин', 3, 2);
