package com.example.awspractice.domain.todo.controller;

import com.example.awspractice.domain.todo.controller.dto.TodoCreateRequestDto;
import com.example.awspractice.domain.todo.controller.dto.TodoResponseDto;
import com.example.awspractice.domain.todo.service.TodoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ActiveProfiles("test")
@WebMvcTest(controllers = TodoController.class)
@DisplayName("Todo : Controller")
public class TodoControllerTest {
    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    private TodoService todoService;

    @Test
    @DisplayName("할일을 생성한다")
    void 할일_생성() throws Exception{
        String title = "테스트할일제목";
        String content = "테스트할일내용";

        TodoCreateRequestDto requestDto = new TodoCreateRequestDto(title, content);

        TodoResponseDto responseDto = new TodoResponseDto(1L, title, content);

        when(todoService.createTodo(title, content)).thenReturn(responseDto);

        ResultActions resultActions = mockMvc.perform(post("/api/todo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)));

        verify(todoService).createTodo(title, content);

        resultActions.andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value(title))
                .andExpect(jsonPath("$.content").value(content));

    }

}
