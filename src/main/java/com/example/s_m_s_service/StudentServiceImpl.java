package com.example.s_m_s_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.s_m_s_entity.Student;
import com.example.s_m_s_repo.StudentRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional

public class StudentServiceImpl implements StudentService {
	
	@Autowired 
	private StudentRepo studentRepo;
	
	@Override
	public Optional<Student>findStudentById(int id){
		return (studentRepo.findById(id));
	} 
	
	@Override
	public List<Student>getAllStudent() {
		return studentRepo.findAll();
	}
	
	@Override
	public Student createStudent(Student student) {
		return studentRepo.save(student);
	}
	
	@Override
	public Object updateStudent(int id, Student updateStudent) {
		updateStudent.setId(id);
		return studentRepo.save(updateStudent);
	}

}
