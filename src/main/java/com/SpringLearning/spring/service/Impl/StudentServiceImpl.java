package com.SpringLearning.spring.service.Impl;

import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.SpringLearning.spring.DTO.AddStudentRequestDto;
import com.SpringLearning.spring.DTO.StudentDto;
import com.SpringLearning.spring.entity.Student;
import com.SpringLearning.spring.repository.StudentRepository;
import com.SpringLearning.spring.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;
	private final ModelMapper modelMapper;

	public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper) {
		this.studentRepository = studentRepository;
		this.modelMapper = modelMapper;
	}

	@Override
	public List<StudentDto> getAllStudents() {

		List<Student> students = studentRepository.findAll();
		List<StudentDto> studentDtoList = students.stream()
				.map(student -> modelMapper.map(student, StudentDto.class)).toList();

		return studentDtoList;
	}

	@Override
	public StudentDto getStudentById(Long id) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));
		
		return modelMapper.map(student, StudentDto.class);
		

	}

	@Override
	public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
		
		Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
		Student student = studentRepository.save(newStudent); 
		
		return modelMapper.map(student, StudentDto.class);
	}

	@Override
	public void deleteStudentById(Long id) {
		if(!studentRepository.existsById(id)) {
			throw new IllegalArgumentException("Student does not exists by Id: " + id);
		}
		studentRepository.deleteById(id);
	}

	@Override
	public StudentDto updateStudentById(Long id, AddStudentRequestDto addStudentRequestDto) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));
		
		modelMapper.map(addStudentRequestDto, student);
		studentRepository.save(student);
		return modelMapper.map(student, StudentDto.class);
	}

	@Override
	public StudentDto updatePartialStudentById(Long id, Map<String, Object> updates) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not found with Id: " + id));
		
		updates.forEach((field, value) -> {
			switch (field) {
			
			case "name": 
				student.setName((String)value);
				break;
			case "email": 
				student.setEmail((String)value);
				break;
				
			default:
				throw new IllegalArgumentException("Field is not Supported");
			}
		});
		
		Student savedStudent = studentRepository.save(student);
		return modelMapper.map(savedStudent, StudentDto.class);
		
		
	}
	
	
	
	

}
