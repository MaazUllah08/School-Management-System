package com.example.s_m_s_entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table (name = "Student")

public class Student {
	
	@Id
	private int id;
	private String name;
	private String email;
	private long phoneNo;
	private String image;

	@JsonBackReference
	@ManyToOne (cascade = CascadeType.ALL)
	@JoinColumn (name = "teacher_id")
	private Teacher teacher ;
}
