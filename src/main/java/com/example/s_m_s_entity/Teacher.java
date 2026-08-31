package com.example.s_m_s_entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Teacher")

public class Teacher {
	
	@Id
	private int id;
	private String name;
	private String email;
	private long phoneNo;
	private String subject;
	
	@JsonManagedReference
	@OneToMany (mappedBy = "teacher" , cascade = CascadeType.ALL)
	private List<Student> students;

}
