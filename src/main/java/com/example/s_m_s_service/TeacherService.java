package com.example.s_m_s_service;

import java.util.List;
import java.util.Optional;

import com.example.s_m_s_entity.Teacher;

public interface TeacherService {

	Optional<Teacher>findTeacherById(int id);
	
	List<Teacher>getAllTeacher() ;
	
	Teacher createTeacher(Teacher teacher) ;
	
	Object updateTeacher(int id, Teacher updateTeacher);
}
