package com.example.s_m_s_controller;

import java.util.List;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.s_m_s_entity.Student;
import com.example.s_m_s_service.StudentService;

@RestController
@RequestMapping("/student")

public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/{id}")
	public Optional<Student> getStudentById (@PathVariable int id){
		return (studentService.findStudentById(id));
	}
	
	@GetMapping
	public List<Student> getAllStudent() {
		return studentService.getAllStudent();
	}
	
	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody Student student) {
		Student saveStudent = studentService.createStudent(student);
		return ResponseEntity.ok(saveStudent);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Object> updateStudent (@PathVariable int id , @RequestBody Student updateStudent){
		return ResponseEntity.ok(studentService.updateStudent(id , updateStudent));
	}
	
	
	}













/*

POST:	http://localhost:8080/student  
 
 {
  "id":1,
  "name":"hamza",
  "email":"xyzz@ytyg",
  "phoneNo":123456789,
  "teacher":{
  "id":1,
  "name":"mustufa",
  "email":"xyzz@ytyg.com",
  "phoneNo":7896056789,
    "subject":"java" 
  
  }
  
}
 
 
 */
