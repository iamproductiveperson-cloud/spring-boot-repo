package com.example.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="book")
@Data
public class Book {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments the ID
	private int book_id;
	
	private String book_name;

	private String author_name;
	private int price;

}
