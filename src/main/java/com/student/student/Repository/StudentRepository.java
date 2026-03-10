package com.student.student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.student.student.Entity.Student;

public interface StudentRepository extends JpaRepository<Student,Integer> {
	boolean existsByName(String name);
}
