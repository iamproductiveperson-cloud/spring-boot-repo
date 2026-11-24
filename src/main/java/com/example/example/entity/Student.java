package com.example.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//JPA

@Entity
@Table(name="student")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Student {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments the ID
	private int id;
	
	@NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
	private String name;
	
	@NotBlank
	@NotNull
	private String course;
	
	@Positive
	private double fees;
	
}
