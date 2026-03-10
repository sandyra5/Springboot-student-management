package com.student.student.Services;

import java.util.List;

import com.student.student.Entity.Student;

public interface StudentServices {
	Student saveStudent(Student student);
	List<Student> getAllStudent();
	Student getById(int id);
	Student updateStudent(int id,Student student);
	void deleteById(int id);

}
