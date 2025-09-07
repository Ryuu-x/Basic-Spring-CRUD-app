package com.SpringLearning.spring.service;

import java.util.List;
import java.util.Map;

import com.SpringLearning.spring.DTO.AddStudentRequestDto;
import com.SpringLearning.spring.DTO.StudentDto;

public interface StudentService {

	List<StudentDto> getAllStudents();

	StudentDto getStudentById(Long id);

	StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

	void deleteStudentById(Long id);

	StudentDto updateStudentById(Long id, AddStudentRequestDto addStudentRequestDto);

	StudentDto updatePartialStudentById(Long id, Map<String, Object> updates);
}
