package com.example.s_m_s_repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.s_m_s_entity.Student;

@Repository

public interface StudentRepo extends JpaRepository<Student, Integer>{

}
