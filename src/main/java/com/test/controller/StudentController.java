package com.test.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Student;
import com.test.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/student/v1/api")
@Tag(name="STUDENT API",description="STUDENT CRUD OPERATIONS WITH JPA")
public class StudentController {
	
	@Autowired
	private StudentService service;

	@PostMapping("/create")
	@Operation(method="getStudentById",description="create student")
	public ResponseEntity<Student> createStudent(@RequestBody Student std)
	{
		Student obj=service.createStudent(std);
		if(std==null)
		{
			return new ResponseEntity<>(obj,HttpStatus.NO_CONTENT);
		}
		else
		     {
		    	 return new ResponseEntity<>(obj,HttpStatus.CREATED);
		     }
	}
	@GetMapping("/{id}")
	
	public ResponseEntity<Optional<Student>> getStudentById(@PathVariable int id)
	{
		Optional<Student> obj=service.getStudentById(id);
		if(id<=0) {
		return new ResponseEntity<>(obj,HttpStatus.BAD_REQUEST);
	}
		else {
			return new ResponseEntity<>(obj,HttpStatus.OK);
		}
	}
	@PutMapping("/{id}")
	@Operation(method="getStudentById",description="update student")
	public ResponseEntity<Student> updateStudnetById(@PathVariable int id,@RequestBody Student std)
	{
		std.setId(id);
		Student obj=service.updateStudentByID(std);
		if(id<=0)
		{
			return new ResponseEntity<>(obj,HttpStatus.BAD_REQUEST);
		}
		else {
			return new ResponseEntity<>(obj,HttpStatus.OK);
		}
	}
	@DeleteMapping("/{id}")
	@Operation(method="getStudentById",description="delete student")
	public ResponseEntity<List<Student>> deleteStudentById(@PathVariable int id)
	{
		List<Student> obj=service.deleteStudentById(id);
		if(id<=0)
		{
			return new ResponseEntity<>(obj,HttpStatus.BAD_REQUEST);
		}
		else {
			return new ResponseEntity<>(obj,HttpStatus.OK);
		}
	}
	@GetMapping
	@Operation(method="getStudentById",description="get all student")
	public ResponseEntity<List<Student>> getAllStudnets()
	{
		List<Student> obj=service.getAllStudent();
		if(obj.isEmpty())
		{
			return new ResponseEntity<>(obj,HttpStatus.BAD_REQUEST);
		}
		else {
			return new ResponseEntity<>(obj,HttpStatus.OK);
		}
	}

}
