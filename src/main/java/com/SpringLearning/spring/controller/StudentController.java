package com.SpringLearning.spring.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringLearning.spring.DTO.AddStudentRequestDto;
import com.SpringLearning.spring.DTO.StudentDto;
import com.SpringLearning.spring.service.StudentService;

import jakarta.validation.Valid;

@RestController
public class StudentController {

	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	@GetMapping("/student/{id}")
	public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
		return ResponseEntity.ok(studentService.getStudentById(id));
	}

	@GetMapping("/AllStudents")
	public ResponseEntity<List<StudentDto>> getAllStudents() {
//		return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
		return ResponseEntity.ok(studentService.getAllStudents());
	}

	@PostMapping("/createStudent")
	public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
	}

	@DeleteMapping("/student/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
		studentService.deleteStudentById(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/student/{id}")
	public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,
			@RequestBody AddStudentRequestDto addStudentRequestDto) {

		return ResponseEntity.ok(studentService.updateStudentById(id, addStudentRequestDto));

	}

	@PatchMapping("/student/{id}")
	public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id,
			@RequestBody Map<String, Object> updates) {
		return ResponseEntity.ok(studentService.updatePartialStudentById(id, updates));

	}

}
