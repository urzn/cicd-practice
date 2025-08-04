package com.example.awspractice.domain.todo.controller.dto;

import com.example.awspractice.domain.todo.domain.model.entity.Todo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TodoResponseDto {

    private Long id;

    private String title;

    private String content;

    public static TodoResponseDto from(Todo todo){
        return new TodoResponseDto(
                todo.getId(),
                todo.getTitle(),
                todo.getContent()
        );
    }
}
