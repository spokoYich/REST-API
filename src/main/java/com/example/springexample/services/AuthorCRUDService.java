package com.example.springexample.services;

import com.example.springexample.dto.AuthorDto;
import com.example.springexample.entities.Author;
import com.example.springexample.repositories.AuthorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Collection;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthorCRUDService implements CRUDInterface<AuthorDto>{
    private final AuthorRepository repository;
    @Override
    public AuthorDto getById(Integer id) {
        Author author = repository.findById(id).orElseThrow();
        return mapToDto(author);
    }

    @Override
    public Collection<AuthorDto> getAll() {
        log.info("Get all");
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public void create(AuthorDto authorDto) {
        log.info("create");
        Author author = mapToEntity(authorDto);
        repository.save(author);
    }

    @Override
    public void update(AuthorDto authorDto) {
        log.info("update");
        Author author = mapToEntity(authorDto);
        repository.save(author);
    }

    @Override
    public void delete(Integer id) {
        log.info("delete");
        repository.deleteById(id);
    }

    public Author mapToEntity(AuthorDto authorDto) {
        Author author = new Author();
        author.setId(authorDto.getId());
        author.setFirstName(authorDto.getFirstName());
        author.setLastName(authorDto.getLastName());
        author.setComments(authorDto.getComments()
                .stream()
                .map(CommentCRUDService::mapToEntity)
                .toList());
        return author;
    }
    public AuthorDto mapToDto(Author author) {
        AuthorDto authorDto = new AuthorDto();
        authorDto.setId(author.getId());
        authorDto.setFirstName(author.getFirstName());
        authorDto.setLastName(author.getLastName());
        authorDto.setComments(author.getComments()
                .stream()
                .map(CommentCRUDService::mapToDto)
                .toList());
        return authorDto;
    }
}
