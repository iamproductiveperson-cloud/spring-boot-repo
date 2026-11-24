package com.example.example.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.example.entity.Student;
import com.example.example.repo.StudentRepository;

@RestController
public class StudentController {
	
	StudentRepository studentRepository;

	public StudentController(StudentRepository studentRepository) {
	this.studentRepository=studentRepository;
	}
	
	@GetMapping("/students")
	List<Student> listOfStudents() {
		return studentRepository.findAll();
	}
	
	@PostMapping("/save")
	Student saveData(@RequestBody Student student) {
		
		System.out.println("  Student Name "+student.getName());
		
	return studentRepository.save(student);
	}
	
	
	@GetMapping("students/count")
	public long getStudentsCounts() {
		return studentRepository.count();
	}
	
	// Pagination
	@GetMapping("student/page")
	public Page<Student> getStudentByPage(@RequestParam int page,@RequestParam int size) {
		
		Pageable pageable = PageRequest.of(page, size);

		return studentRepository.findAll(pageable);
	}

	// Sorting
	@GetMapping("student/sort-page")
	public Page<Student> getStudentByNameSort(@RequestParam int page, @RequestParam int size,
			@RequestParam String field, @RequestParam String direction) {

		Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(field).descending() : Sort.by(field).ascending();

		Pageable pageable = PageRequest.of(page, size, sort);

		return studentRepository.findAll(pageable);
	}
	
	
	
}
