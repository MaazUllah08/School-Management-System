package com.example.s_m_s_service;

import java.util.List;
import java.util.Optional;

import com.example.s_m_s_entity.Student;

public interface StudentService {
	
	Optional<Student>findStudentById(int id);
	
	List<Student>getAllStudent() ;
	
	Student createStudent(Student student);
	
	Object updateStudent(int id, Student updateStudent) ;

}
