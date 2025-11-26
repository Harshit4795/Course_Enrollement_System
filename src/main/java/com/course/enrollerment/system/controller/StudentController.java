package com.course.enrollerment.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.course.enrollerment.system.dto.CourseDto;
import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.entity.Student;
import com.course.enrollerment.system.response.ResponseStructure;
import com.course.enrollerment.system.services.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController 
{

	@Autowired
	private StudentService service;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Student>> addStudent(@RequestBody Student student)
	{
		return service.SaveData(student);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Student>> getStudentById(@PathVariable int id)
	{
		return service.getById(id);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudent()
	{
		return service.getData();
	}
	
	@GetMapping("/{id}/course")
	public ResponseEntity<ResponseStructure<List<CourseDto>>> getCourseByStudentId(@PathVariable int id){
		return service.getCourseByStudentId(id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Student>> UpdateStudent(@RequestBody Student student,@PathVariable int id)
	{
		return service.updateRecord(student, id);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteStudent()
	{
		return service.deleteAllData();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Student>> deleteStudentById(@PathVariable int id)
	{
		return service.deleteById(id);
	}
	
	
}
