package com.example.s_m_s_repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.s_m_s_entity.Teacher;

@Repository

public interface TeacherRepo extends JpaRepository<Teacher, Integer>{

}
