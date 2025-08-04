package com.example.awspractice.domain.todo.service;

import com.example.awspractice.domain.todo.controller.dto.TodoCreateRequestDto;
import com.example.awspractice.domain.todo.controller.dto.TodoResponseDto;
import com.example.awspractice.domain.todo.domain.model.entity.Todo;
import com.example.awspractice.domain.todo.domain.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TodoService {

    private final TodoRepository todoRepository;

    @Transactional
    public TodoResponseDto createTodo(String title, String content){

        Todo todo = Todo.create(title, content);
        Todo save = todoRepository.save(todo);

        return TodoResponseDto.from(save);
    }

}
