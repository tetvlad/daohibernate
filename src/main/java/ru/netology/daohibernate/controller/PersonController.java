package ru.netology.daohibernate.controller;

import org.springframework.web.bind.annotation.*;
import ru.netology.daohibernate.entity.Person;
import ru.netology.daohibernate.repository.PersonRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository repository;

    public PersonController(PersonRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return repository.findByCityOfLiving(city);
    }

    @GetMapping("/younger-than")
    public List<Person> getYoungerThan(@RequestParam int age) {
        return repository.findByIdAgeLessThanOrderByIdAgeAsc(age);
    }

    @GetMapping("/by-name-surname")
    public Optional<Person> getByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        return repository.findByIdNameAndIdSurname(name, surname);
    }

    @GetMapping
    public List<Person> getAll() {
        return repository.findAll();
    }
}
