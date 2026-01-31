#### Переписан репозиторий для работы с БД на основе методов-запросов:

- основные методы для CRUD операций;
- создан метод принимающий название города (city) + возвращает Entity из базы данных, соответствующие этому city;
- создан метод принимающий возраст (age) + возвращает Entity из базы данных, которые меньше переданного age и отсортированы по возрастанию;
- создан метод принимающий имя и фамилию (name и surname) + возвращает Entity из базы данных, которые соответствуют сочетанию name и surname и являются Optional.

<img width="1576" height="95" alt="image" src="https://github.com/user-attachments/assets/39bbd77b-e951-4daa-a249-3052ae462a1a" />

<img width="1657" height="82" alt="image" src="https://github.com/user-attachments/assets/d0343539-8cc8-43cf-a5ae-edb25f44e4e5" />

<img width="831" height="95" alt="image" src="https://github.com/user-attachments/assets/c99aacc8-7d4a-4b9e-a8a2-4ea30e3eca34" />


#### Добавлена миграция для инициализации схемы данных и тестовых данных для проверки работоспособности.

#### Добавлен docker-compose файл для запуска СУБД.
