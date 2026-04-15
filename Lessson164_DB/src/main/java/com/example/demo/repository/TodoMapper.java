package com.example.demo.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.demo.form.TodoWithoutId;
import com.example.demo.schemas.Status;
import com.example.demo.schemas.Todo;

@Mapper
public interface TodoMapper {
	
	public List<Todo> getList(@Param("status")Status status,@Param("title")String title);
	
	public void add(Todo todo);
	
	public Todo getOne(int id);
	
	public boolean delete(int id);

	public boolean update(@Param("id") int id, @Param("form") TodoWithoutId form);
	
	
}
