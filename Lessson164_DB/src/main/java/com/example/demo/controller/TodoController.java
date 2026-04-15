package com.example.demo.controller;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.form.TodoWithoutId;
import com.example.demo.schemas.Status;
import com.example.demo.schemas.Todo;
import com.example.demo.service.TodoService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class TodoController {

	private final TodoService todoService;

	//ResponseEntityはAIに教えてもらって書きました。@RequestParamの条件指定も。
	@GetMapping("/todos")
	public ResponseEntity<List<Todo>> getList(@RequestParam(required = false) Status status,
			@RequestParam(required = false) String title) {
		List<Todo> result = todoService.getList(status, title);
		return ResponseEntity
				.status(200)
				.body(result);
	}

	@PostMapping("/todos")
	public ResponseEntity<?> add(@Valid @RequestBody TodoWithoutId form,
			BindingResult result) {
		if (result.hasErrors()) {
			String errorMessage = result.getFieldError().getDefaultMessage();

			return ResponseEntity
					.status(400)
					.body(Map.of("error", errorMessage));
		}

		Todo todo = new Todo();
		todo.setTitle(form.getTitle());
		todo.setStatus(form.getStatus());
		todo.setDetails(form.getDetails());

		Todo created = todoService.add(todo);
		return ResponseEntity
				.status(201)
				.body(created);
	}

	@GetMapping("/todos/{id}")
	public ResponseEntity<?> getOne(@PathVariable int id) {
		Todo todo = todoService.getOne(id);
		if (todo == null) {
			return ResponseEntity
					.status(404)
					.body(Map.of("error", "TODO not found"));
		}
		return ResponseEntity
				.status(200)
				.body(todo);
	}

	@DeleteMapping("/todos/{id}")
	public ResponseEntity<?> delete(@PathVariable int id) {
		boolean exist = todoService.delete(id);
		if (!exist) {
			return ResponseEntity
					.status(404)
					.body(Map.of("error", "TODO not found"));
		}
		return ResponseEntity
				.noContent()
				.build();
	}

	@PutMapping("/todos/{id}")
	public ResponseEntity<?> update(@PathVariable int id, @Valid @RequestBody TodoWithoutId form,
			BindingResult result) {

		if (result.hasErrors()) {
			String errorMessage = result.getFieldError().getDefaultMessage();
			return ResponseEntity
					.status(400)
					.body(Map.of("error", errorMessage));
		}
		boolean ok = todoService.update(id, form);
		if (!ok) {
			return ResponseEntity
					.status(404)
					.body(Map.of("error", "TODO not found"));
		}
		Todo Updated=todoService.getOne(id);
		return ResponseEntity
				.status(200)
				.body(Updated);
	}
}
