package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

import java.util.List;

@RestController
@CrossOrigin(origins="*")
public class StudentController {
	@Autowired
StudentRepository repo;
	
	//getallStudents
	@GetMapping("/students")
	public List<Student>getAllStudents()
	{
		List<Student>students=repo.findAll();
		return students;
	}
	
	//getstudentsbyid
	
	@GetMapping("/students/{id}")
	public Student getStudent(@PathVariable int id)
	{
		Student student= repo.findById(id).get();
		return student;
	}
	
	//addingstudents
	@PostMapping("/addstudents")
	@ResponseStatus(code=HttpStatus.CREATED)//for getting status:201 created instead of 200OK
	public void createStudent(@RequestBody Student student)
	{
		repo.save(student);
	}

	//updatestudentsbyid
	@PutMapping("/update/{id}")
	public Student updateStudents(@PathVariable int id,@RequestBody Student updateStudent)
	{
	Student student=repo.findById(id).get();
	if(updateStudent.getBranch()!=null)   
	{
	student.setName(updateStudent.getName());
	
	}
	
	if (updateStudent.getPercent()!=0)
	{
		
	student.setPercent(updateStudent.getPercent());
	}
	
	if(updateStudent.getName()!=null)
	{
	student.setBranch(updateStudent.getBranch());
	}
	repo.save(student);
	

	return student;
	}
	
	
	//deletebasedonid
	@DeleteMapping("/delete/{id}")
public void deleteStudent(@PathVariable int id)
{
		Student student=repo.findById(id).get();
		repo.delete(student);
}
	
}
