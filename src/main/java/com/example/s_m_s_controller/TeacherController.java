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

import com.example.s_m_s_entity.Teacher;
import com.example.s_m_s_service.TeacherService;

@RestController
@RequestMapping("/teacher")

public class TeacherController {
	
	@Autowired
	private TeacherService teacherService;
	
	@GetMapping("/{id}")
	public Optional<Teacher> getTeacherById (@PathVariable int id){
		return (teacherService.findTeacherById(id));
	}
	
	@GetMapping
	public List<Teacher> getAllTeacher() {
		return teacherService.getAllTeacher();
	}
	
	@PostMapping
	public ResponseEntity<Teacher> createTeacher(@RequestBody Teacher teacher) {
		Teacher saveTeacher = teacherService.createTeacher(teacher);
		return ResponseEntity.ok(saveTeacher);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Object> updateTeacher (@PathVariable int id , @RequestBody Teacher updateTeacher){
		return ResponseEntity.ok(teacherService.updateTeacher(id , updateTeacher));
	}

	
}





















/*

POST:	http://localhost:8080/teacher	
{
  "id":2,
  "name":"mustufa",
  "email":"xyzz@ytyg.com",
  "phoneNo":7896056789,
    "subject":"java",
  "students":[
    {
  "id":2,
  "name":"maaz",
  "email":"xyzz@ytyg.com",
  "phoneNo":88870056789
  
  }
 ] 
}


*/