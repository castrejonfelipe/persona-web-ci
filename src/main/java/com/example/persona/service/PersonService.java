package com.example.persona.service;

import com.example.persona.model.Person;

import java.util.List;
import java.util.Optional;

public interface PersonService {
    List<Person> findAll();

    Optional<Person> findById(Long id);

    Person save(Person p);

    void deleteById(Long id);
}
