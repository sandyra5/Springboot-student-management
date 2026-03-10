package com.student.student.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.student.student.Entity.Student;
import com.student.student.Repository.StudentRepository;
import com.student.student.Services.StudentServices;
@Service
public class Studentserviceimpl implements StudentServices {
	@Autowired
	private StudentRepository repo;
	

	@Override
	public Student saveStudent(Student student) {
		if(repo.existsByName(student.getName())) {
			throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Student already present"
	            );
		}
		return repo.save(student);
	}

	@Override
	public List<Student> getAllStudent() {
		return repo.findAll();
	}

	@Override
	public Student getById(int id) {
		return repo.findById(id).orElse(null);
	}

	@Override
	public Student updateStudent(int id, Student student) {
		Student existing=repo.findById(id).orElse(null);
		if(existing!=null) {
			existing.setName(student.getName());
			existing.setMark(student.getMark());
			return repo.save(existing);
		}
		return null;
	}

	@Override
	public void deleteById(int id) {
		repo.deleteById(id);
		
	}

}
