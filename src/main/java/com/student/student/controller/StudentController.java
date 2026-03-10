package com.student.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.student.Entity.Student;
import com.student.student.Services.StudentServices;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private StudentServices ser;
	
	@PostMapping
	public Student saveStudent(@RequestBody Student student) {
		return ser.saveStudent(student);
	}
	
	@GetMapping
	public List<Student> getAllStudent(){
		return ser.getAllStudent();
	}
	
	@GetMapping("/{id}")
	public Student getById(@PathVariable int id) {
		return ser.getById(id);
	}
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable int id,@RequestBody Student student) {
		return ser.updateStudent(id, student);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable int id) {
		ser.deleteById(id);
	}
	

}
