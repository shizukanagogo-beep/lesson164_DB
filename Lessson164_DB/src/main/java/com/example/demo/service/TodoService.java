package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.form.TodoWithoutId;
import com.example.demo.repository.TodoMapper;
import com.example.demo.schemas.Status;
import com.example.demo.schemas.Todo;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class TodoService {
	@Autowired
	private final TodoMapper todoMapper;

	public List<Todo> getList(Status status,String title) {
		return todoMapper.getList(status, title);
	}

	public Todo add(Todo todo) {
		 todoMapper.add(todo);
		 return todo;
	}

	public Todo getOne(int id) {
		return todoMapper.getOne(id);
	}

	public boolean delete(int id) {
		return todoMapper.delete(id);
	}

	public boolean update(int id, TodoWithoutId form) {
		return todoMapper.update(id, form);

	}
}
