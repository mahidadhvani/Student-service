package com.example.Student_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@PostMapping
	public ResponseEntity<Student> addStudent(@RequestBody Student student)
	{		
		Student s= studentService.AddStudent(student);
		return ResponseEntity.ok(student);
	}
	
	@GetMapping
	public List<Student> showall(){
	 return studentService.showAlldata();
		
	}
	@GetMapping("/{id}")                                       
	public ResponseEntity<?> fetchByid(@PathVariable long id)
	{
	  return studentService.fetchStudentById(id);
	}
	
	
	

}
