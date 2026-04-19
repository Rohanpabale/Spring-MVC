package com.mvc.service;

import java.util.List;

import com.mvc.entity.Student;

public interface StudentService {
void saveNewStudent(Student student);
public List<Student> getAllStudentData();
Student getStudentById(int id);
void deleteData(Student student);
void updateData(Student student);
}
