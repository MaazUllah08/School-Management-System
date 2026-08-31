package com.example.s_m_s_service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.s_m_s_entity.Student;
import com.example.s_m_s_entity.Teacher;
import com.example.s_m_s_repo.TeacherRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional

public class TeacherServiceImpl implements TeacherService {

	@Autowired
	private TeacherRepo teacherRepo;
	
	@Override
	public Optional<Teacher>findTeacherById(int id){
		return (teacherRepo.findById(id));
	}
	
	@Override
	public List<Teacher>getAllTeacher() {
		return teacherRepo.findAll();
	}
	
	@Override
	public Teacher createTeacher(Teacher teacher) {
		for (Student student : teacher.getStudents()) {
			student.setTeacher(teacher);
		}
		return teacherRepo.save(teacher);
	}
	
	@Override
	public Object updateTeacher(int id, Teacher updateTeacher) {
		updateTeacher.setId(id);
		return teacherRepo.save(updateTeacher);
	}
}
