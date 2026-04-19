package com.mvc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mvc.entity.Student;
import com.mvc.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public void saveNewStudent(Student student) {
		this.studentRepository.saveNewStudent(student);

	}

	@Override
	public List<Student> getAllStudentData() {
		return this.studentRepository.getAllStudentData();

	}

	@Override
	public Student getStudentById(int id) {
		return this.studentRepository.getById(id);
	}

	@Override
	public void deleteData(Student student) {
		this.studentRepository.deleteData(student);
		
	}

	@Override
	public void updateData(Student student) {
		this.studentRepository.updateData(student);
		
	}

}
