package com.example.School_Management_System;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.example.s_m_s_entity")
@EnableJpaRepositories("com.example.s_m_s_repo")
@ComponentScan({"com.example.s_m_s_service", "com.example.s_m_s_controller", "com.example.s_m_s_repo", "com.example.s_m_s_entity"})

public class SchoolManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SchoolManagementSystemApplication.class, args);
	}

}
