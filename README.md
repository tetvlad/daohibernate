#### Создано Spring Boot приложение с зависимостями на два стартера — spring-boot-starter-data-jpa и spring-boot-starter-web.

#### Создано Entity, которая соответствует таблице из условий задачи «Таблица пользователей».

#### Реализовано:

- репозиторий для работы с БД.
- класс с аннотацией Repository
- использовано EntityManager;
- создан метод getPersonsByCity(String city), который принимает название города и возвращает Entity из базы данных, соответствующие этому city.
- контроллер с методом-обработчиком GET-метода запроса. Запрос вида localhost:8080/persons/by-city?city=Moscow:

<img width="1052" height="104" alt="image" src="https://github.com/user-attachments/assets/280ace5c-ae6b-4058-a096-2bba6d89f461" />

 
