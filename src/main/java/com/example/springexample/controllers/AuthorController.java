package com.example.springexample.controllers;

import com.example.springexample.dto.AuthorDto;
import com.example.springexample.services.AuthorCRUDService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping(path = "/authors")
public class AuthorController {
    private final AuthorCRUDService authorService;

    public AuthorController(AuthorCRUDService authorService) {
        this.authorService = authorService;
    }
    @GetMapping
    public Collection<AuthorDto> getAll() {
        return authorService.getAll();
    }
    @PostMapping
    public void create(@RequestBody AuthorDto authorDto) {
        authorService.create(authorDto);
    }
    @PutMapping
    public void update(@RequestParam Integer id, @RequestBody AuthorDto authorDto) {
        authorDto.setId(id);
        authorService.update(authorDto);
    }
    @DeleteMapping(path = "/{id}")
    public void delete(@PathVariable Integer id) {
        authorService.delete(id);
    }
}
