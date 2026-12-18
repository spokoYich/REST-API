package com.example.springexample.controllers;

import com.example.springexample.dto.CommentDto;
import com.example.springexample.services.CommentCRUDService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping(path = "/comment")
public class CommentController {
    private final CommentCRUDService exampleService;

    public CommentController(CommentCRUDService exampleService) {
        this.exampleService = exampleService;
    }

    @GetMapping(path = "/{id}")
    public CommentDto getById(@PathVariable Integer id) {
        return exampleService.getById(id);
    }
    @GetMapping
    public Collection<CommentDto> getAll() {
        return exampleService.getAll();
    }
    @PostMapping
    public void post(@RequestBody CommentDto item) {
        exampleService.create(item);
    }
    @PutMapping
    public void put(@RequestParam Integer id,@RequestBody CommentDto item) {
        item.setId(id);
        exampleService.update(item);
    }
    @DeleteMapping(path = "/{id}")
    public void delete(@PathVariable Integer id) {
        exampleService.delete(id);
    }
}
