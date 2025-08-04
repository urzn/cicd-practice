package com.example.awspractice.domain.todo.service;

import com.example.awspractice.domain.todo.controller.dto.TodoCreateRequestDto;
import com.example.awspractice.domain.todo.controller.dto.TodoResponseDto;
import com.example.awspractice.domain.todo.domain.model.entity.Todo;
import com.example.awspractice.domain.todo.domain.repository.TodoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ReflectiveInvocationContext;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    @Test
    void 할일을_생성한다(){

        String title = "테스트할일제목";
        String content = "테스트할일내용";
        Todo todo = Todo.create(title, content);
        ReflectionTestUtils.setField(todo, "id", 1L);

        when(todoRepository.save(any(Todo.class))).thenReturn(todo);

        //when
        TodoResponseDto todoResponseDto = todoService.createTodo(title, content);

        //then
        assertThat(todoResponseDto).isNotNull();
        assertThat(todoResponseDto.getId()).isEqualTo(1L);
        assertThat(todoResponseDto.getTitle()).isEqualTo(title);
        assertThat(todoResponseDto.getContent()).isEqualTo(content);

        verify(todoRepository).save(any(Todo.class));

    }
}
