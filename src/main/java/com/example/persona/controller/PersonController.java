package com.example.persona.controller;

import com.example.persona.model.Person;
import com.example.persona.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/persons")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/persons";
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("persons", service.findAll());
        return "persons/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("person", new Person());
        return "persons/form";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("person") Person person, BindingResult br) {
        if (br.hasErrors()) return "persons/form";
        service.save(person);
        return "redirect:/persons";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Optional<Person> p = service.findById(id);
        if (p.isEmpty()) return "redirect:/persons";
        model.addAttribute("person", p.get());
        return "persons/form";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/persons";
    }
}
