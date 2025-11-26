package com.course.enrollerment.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.course.enrollerment.system.dto.StudentResponse;
import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.entity.Instructor;
import com.course.enrollerment.system.entity.Student;
import com.course.enrollerment.system.response.ResponseStructure;
import com.course.enrollerment.system.services.InstructorServices;
@RestController
@RequestMapping("/instructor")
public class InstructorController 
{
	@Autowired
	private InstructorServices service;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Instructor>> save(@RequestBody Instructor instructor)
	{
		return service.saveRecord(instructor);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Instructor>> getInstructorById(@PathVariable int id)
	{
		return service.getById(id);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Instructor>>> getAll()
	{
		return service.getAll();
	}
	
	@GetMapping("/{id}/student")
	public ResponseEntity<ResponseStructure<List<StudentResponse>>> getStudentByInstructorId(@PathVariable int id)
	{
		return service.getStudentByInstructorId(id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Instructor>> UpdateInstructor(@RequestBody Instructor instructor,@PathVariable int id)
	{
		return service.updateById(instructor, id);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<Instructor>> deleteAll()
	{
		return service.delete();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Instructor>> deleteById(@PathVariable int id)
	{
		return service.deleteById(id);
	}
	
}
