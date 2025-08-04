package com.example.awspractice.domain.todo.domain.model.entity;

import com.example.awspractice.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Todo extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    public static Todo create(String title, String content){
        Todo todo = new Todo();
        todo.title = title;
        todo.content = content;
        return todo;
    }
}
