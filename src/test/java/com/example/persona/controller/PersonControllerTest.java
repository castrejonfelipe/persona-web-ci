package com.example.persona.controller;

import com.example.persona.model.Person;
import com.example.persona.service.PersonService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PersonController.class)
@Import(PersonControllerTest.MockConfig.class)
public class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PersonService personService;

    @Test
    void homeRedirectsToPersons() throws Exception {
        mockMvc.perform(get("/persons/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/persons"));
    }

    @Test
    void listReturnsPersonsView() throws Exception {
        when(personService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/persons"))
                .andExpect(status().isOk())
                .andExpect(view().name("persons/list"))
                .andExpect(model().attributeExists("persons"));
    }

    @Test
    void createFormReturnsFormView() throws Exception {
        mockMvc.perform(get("/persons/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("persons/form"))
                .andExpect(model().attributeExists("person"));
    }

    @Test
    void saveValidPersonRedirects() throws Exception {
        mockMvc.perform(post("/persons")
                        .param("nombre", "Juan")
                        .param("apellido", "Pérez")
                        .param("email", "juan@example.com")
                        .param("edad", "25"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/persons"));

        verify(personService, times(1)).save(any(Person.class));
    }

    @Test
    void saveInvalidPersonReturnsForm() throws Exception {
        mockMvc.perform(post("/persons")
                        .param("nombre", "") // inválido
                        .param("apellido", "") // inválido
                        .param("email", "correo-no-valido") // inválido
                        .param("edad", "-5")) // inválido
                .andExpect(status().isOk())
                .andExpect(view().name("persons/form"))
                .andExpect(model().attributeHasFieldErrors("person", "nombre", "apellido", "email", "edad"));
    }

    @Test
    void editExistingPersonReturnsForm() throws Exception {
        Person person = new Person();
        person.setId(1L);
        person.setNombre("Ana");
        when(personService.findById(1L)).thenReturn(Optional.of(person));

        mockMvc.perform(get("/persons/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("persons/form"))
                .andExpect(model().attributeExists("person"));
    }

    @Test
    void editNonExistingPersonRedirects() throws Exception {
        when(personService.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/persons/edit/99"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/persons"));
    }

    @Test
    void deletePersonRedirects() throws Exception {
        mockMvc.perform(post("/persons/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/persons"));

        verify(personService).deleteById(1L);
    }

    // Mock config para reemplazar @MockBean
    @TestConfiguration
    static class MockConfig {
        @Bean
        public PersonService personService() {
            return Mockito.mock(PersonService.class);
        }
    }
}
