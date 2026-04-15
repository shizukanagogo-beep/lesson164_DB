package com.example.demo.schemas;

import lombok.Data;

@Data
public class Todo {
	private int id;
	private String title;
	private Status status;
	private String details;
}
