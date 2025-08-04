package com.example.awspractice.domain.todo.controller.dto;

import lombok.Getter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
public class TodoCreateRequestDto {

    private String title;

    private String content;

    public TodoCreateRequestDto(String title, String content){
        this.title = title;
        this.content = content;
    }
}
