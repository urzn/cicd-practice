package com.example.awspractice.domain.todo.controller;

import com.example.awspractice.domain.todo.controller.dto.TodoCreateRequestDto;
import com.example.awspractice.domain.todo.controller.dto.TodoResponseDto;
import com.example.awspractice.domain.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/todo")
public class TodoController {

    private final TodoService todoService;

    @PostMapping
    public ResponseEntity<TodoResponseDto> createTodo(
            @RequestBody TodoCreateRequestDto requestDto
    ){
        TodoResponseDto responseDto = todoService.createTodo(requestDto.getTitle(), requestDto.getContent());

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

}
