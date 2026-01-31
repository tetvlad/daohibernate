package ru.netology.daohibernate.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.daohibernate.entity.Person;
import ru.netology.daohibernate.repository.PersonRepository;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.getPersonsByCity(city);
    }
}
