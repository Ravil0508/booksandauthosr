# Библиотека книг и авторов

### Книги

**list-books** - Список всех книг  
Формат: `list-books`

**get-book** - Получить книгу по ID  
Формат: `get-book --id <ID>`

**create-book** - Создать новую книгу  
Формат: `create-book --title <НАЗВАНИЕ> --authorId <ID_АВТОРА> --genreId <ID_ЖАНРА>`  
Все параметры обязательны

**update-book** - Обновить книгу  
Формат: `update-book --id <ID> [--title <НАЗВАНИЕ>] [--authorId <ID_АВТОРА>] [--genreId <ID_ЖАНРА>]`  
Параметры `title`, `authorId`, `genreId` опциональны

**delete-book** - Удалить книгу  
Формат: `delete-book --id <ID>`

### Авторы

**list-authors** - Список всех авторов  
Формат: `list-authors`

**get-author** - Получить автора по ID  
Формат: `get-author --id <ID>`

### Жанры

**list-genres** - Список всех жанров  
Формат: `list-genres`

**get-genre** - Получить жанр по ID  
Формат: `get-genre --id <ID>`

### Система

**help** - Справка по командам  
Формат: `help`

**exit / quit** - Выход из приложения  
Формат: `exit` или `quit`
