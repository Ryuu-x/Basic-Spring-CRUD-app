package com.SpringLearning.spring.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SpringLearning.spring.entity.Student;


@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
	
}
