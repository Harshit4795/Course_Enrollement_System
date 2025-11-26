package com.course.enrollerment.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.course.enrollerment.system.dto.CourseDto;
import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.response.ResponseStructure;
import com.course.enrollerment.system.services.CourseServices;

@RestController
@RequestMapping("/course")
public class CourseController 
{
	@Autowired
	private CourseServices service;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Course>> addCourse(@RequestBody CourseDto courseDto)
	{
		return service.saveRecord(courseDto);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Course>> getCourseById(@PathVariable int id)
	{
		return service.getById(id);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Course>>> getAllCourse()
	{
		return service.getRecord();
	}
	
	@GetMapping("/{instructorId}/instructor")
	public ResponseEntity<ResponseStructure<List<Course>>> getCourseByInstructorId(@PathVariable int instructorId){
		return service.getCourseByInstructorId(instructorId);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Course>> UpdateCourse(@PathVariable int id,@RequestBody Course course)
	{
		return service.updateById(id, course);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<Course>> deleteCourse()
	{
		return service.delete();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Course>> deleteById(@PathVariable int id)
	{
		return service.deleteById(id);
	}
}
