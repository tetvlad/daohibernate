package ru.netology.daohibernate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.netology.daohibernate.entity.Person;
import ru.netology.daohibernate.entity.PersonId;

import java.util.List;
import java.util.Optional;

public interface PersonRepository
        extends JpaRepository<Person, PersonId> {

    List<Person> findByCityOfLiving(String city);

    List<Person> findByIdAgeLessThanOrderByIdAgeAsc(int age);

    Optional<Person> findByIdNameAndIdSurname(String name, String surname);
}
