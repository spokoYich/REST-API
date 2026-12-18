package com.example.springexample.dto;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AuthorDto {

    private Integer id;
    private String firstName;
    private String lastName;
    private List<CommentDto> comments;
}
