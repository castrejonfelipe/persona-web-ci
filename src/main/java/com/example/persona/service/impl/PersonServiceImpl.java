package com.example.persona.service.impl;

import com.example.persona.model.Person;
import com.example.persona.repository.PersonRepository;
import com.example.persona.service.PersonService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository repo;

    public PersonServiceImpl(PersonRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Person> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<Person> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public Person save(Person p) {
        return repo.save(p);
    }

    @Override
    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
