package com.example.awspractice.domain.todo.domain.repository;

import com.example.awspractice.domain.todo.domain.model.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
