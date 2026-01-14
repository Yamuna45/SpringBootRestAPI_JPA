package com.test.dao.impl;
 
import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
 
import com.test.dao.StudentDAO;
import com.test.entity.Student;
import com.test.repository.StudentRepository;
 
@Repository
public class StudentDAOImpl implements StudentDAO{
    
	@Autowired
	private StudentRepository repository;
	
	@Override
	public Student createStudent(Student std) {
		// TODO Auto-generated method stub
		return repository.save(std);
	}
 
	@Override
	public Optional<Student> getStudentById(int id) {
		// TODO Auto-generated method stub
		return repository.findById(id);
	}
 
	@Override
	public List<Student> deleteStudentById(int id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);
		return repository.findAll();
	}
 

	@Override
	public Student updateStudentByID(Student std) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
 
}