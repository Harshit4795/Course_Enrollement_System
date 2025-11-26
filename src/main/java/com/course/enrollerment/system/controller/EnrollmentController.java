package com.course.enrollerment.system.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.course.enrollerment.system.dto.EnrollmentDto;
import com.course.enrollerment.system.entity.Enrollment;
import com.course.enrollerment.system.response.ResponseStructure;
import com.course.enrollerment.system.services.EnrollmentSrvices;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController 
{
	@Autowired
	private EnrollmentSrvices service;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Enrollment>> addEnrollment(@RequestBody  EnrollmentDto enrollmentDto)
	{
		return service.saveRecord(enrollmentDto);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Enrollment>> getEnrollmentById(@PathVariable int id)
	{
		return service.getById(id);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getAllEnrollment()
	{
		return service.getAll();
	}
	@GetMapping("/{studentId}/student")
	public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentByStudentId(@PathVariable int studentId)
	{
		return service.getEnrollmentByStudentId(studentId);
	}
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Enrollment>> updateByID(@PathVariable int id, @RequestBody Enrollment enrollment)
	{
		return service.updateById(id, enrollment);
	}
	
	@DeleteMapping
	public ResponseEntity<ResponseStructure<Enrollment>> deleteEnrollment(@RequestBody  Enrollment enrolment)
	{
		return service.delete(enrolment);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Enrollment>> deleteById(@PathVariable int id, @PathVariable Enrollment enrolment)
	{
		return service.deleteById(id, enrolment);
	}
}
