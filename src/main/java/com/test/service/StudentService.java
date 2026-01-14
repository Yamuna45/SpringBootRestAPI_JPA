package com.test.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.test.entity.Student;

@Service
public interface StudentService {
	public Student createStudent(Student std);
	public Optional <Student> getStudentById(int id);
	public Student updateStudentByID(Student std);
	public List<Student> deleteStudentById(int id);
	public List<Student> getAllStudent();


}
