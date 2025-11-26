package com.course.enrollerment.system.services;

import java.util.List;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.course.enrollerment.system.dto.EnrollmentDto;
import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.entity.Enrollment;
import com.course.enrollerment.system.entity.Student;
import com.course.enrollerment.system.exception.*;
import com.course.enrollerment.system.repository.CourseRepository;
import com.course.enrollerment.system.repository.EnrollmentRepository;
import com.course.enrollerment.system.repository.StudentRepository;
import com.course.enrollerment.system.response.ResponseStructure;

import ch.qos.logback.core.model.conditional.ThenModel;

@Service
public class EnrollmentSrvices 
{
	@Autowired
	private EnrollmentRepository  enrolRepository;
	
	@Autowired
	private StudentRepository studentRep;
	
	@Autowired
	private CourseRepository courseRep;
	//Insert the record
		public ResponseEntity<ResponseStructure<Enrollment>> saveRecord(EnrollmentDto enrollmentDto)
		{
			
			Student student =studentRep.findById(enrollmentDto.getStudentId()).orElseThrow(()-> new IdNotFoundException());
			
			Course course= courseRep.findById(enrollmentDto.getCourseId()).orElseThrow(()-> new IdNotFoundException());
			
			Enrollment enrollment=new Enrollment();
					
			enrollment.setStudent(student);
			enrollment.setCourse(course);
			
			ResponseStructure<Enrollment> response =new ResponseStructure<Enrollment>();
			enrolRepository.save(enrollment);
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Enrollment save Successfully");
			response.setData(enrollment);
			return new ResponseEntity<ResponseStructure<Enrollment>>(response, HttpStatus.CREATED);
		}
		
		//Get all the enrollment
		public ResponseEntity<ResponseStructure<List<Enrollment>>> getAll()
		{
			ResponseStructure<List<Enrollment>> response =new ResponseStructure<List<Enrollment>>();
			List<Enrollment> list=enrolRepository.findAll();
			if(list.isEmpty()) 
			{
				throw new RecordNotPresentException();
			}
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Enrollments fetched successfully.");
			response.setData(list);
			return new ResponseEntity<ResponseStructure<List<Enrollment>>>(response, HttpStatus.OK);
		}
		
		//Get the record by id
		public ResponseEntity<ResponseStructure<Enrollment>> getById(int id)
		{
			ResponseStructure<Enrollment> response =new ResponseStructure<Enrollment>();
			Optional<Enrollment> opt=enrolRepository.findById(id);
			
			if(opt.isPresent())
			{
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Enrollment fetched successfully");
				response.setData(opt.get());
				return new ResponseEntity<ResponseStructure<Enrollment>>(response, HttpStatus.OK);
			}
			else
			{
				throw new IdNotFoundException();
			}
			
		}
		
		//get enrollment by student id
		public ResponseEntity<ResponseStructure<List<Enrollment>>> getEnrollmentByStudentId(int studentid)
		{
			List<Enrollment> enrollment=enrolRepository.findEnrollmentByStudentId(studentid);
			if(enrollment.isEmpty()) {
				throw new IdNotFoundException();
			}
			
			ResponseStructure<List<Enrollment>> response =new ResponseStructure<List<Enrollment>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Enrollments fetched successfully for the student.");
			response.setData(enrollment);
			return new ResponseEntity<ResponseStructure<List<Enrollment>>>(response, HttpStatus.OK);
			
		}
		
		// Update Record by id
		public ResponseEntity<ResponseStructure<Enrollment>> updateById(int id,Enrollment enrollment)
		{
			ResponseStructure<Enrollment> response=new ResponseStructure<Enrollment>();
			Optional<Enrollment> opt=enrolRepository.findById(id);
			if(opt.isPresent())
			{
				Enrollment updateEnrollment=opt.get();
				updateEnrollment.setEnrollmentDate(enrollment.getEnrollmentDate());
				updateEnrollment.setStudent(enrollment.getStudent());
				updateEnrollment.setCourse(enrollment.getCourse());
				
				Enrollment saveEnrol=enrolRepository.save(updateEnrollment);
				
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Enrollment updated successfully.");
				response.setData(saveEnrol);
				return new ResponseEntity<ResponseStructure<Enrollment>>(response, HttpStatus.OK);
			}
			else 
			{
				throw new IdNotFoundException();
			}
			
		}
		
		//Delete the record
		public ResponseEntity<ResponseStructure<Enrollment>> delete(Enrollment enrollment)
		{
			ResponseStructure<Enrollment> response =new ResponseStructure<Enrollment>();
			enrolRepository.delete(enrollment);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Enrollment deleted successfully");
			return new ResponseEntity<ResponseStructure<Enrollment>>(response, HttpStatus.NOT_FOUND);
			
		}
		
		//Delete the record by id
		public ResponseEntity<ResponseStructure<Enrollment>> deleteById(int id, Enrollment enrollment)
		{
			ResponseStructure<Enrollment> response =new ResponseStructure<Enrollment>();
			Optional<Enrollment> opt=enrolRepository.findById(id);
			
			if(opt.isPresent())
			{
				enrolRepository.delete(enrollment);
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("Enrollment delete successfully");
				return new ResponseEntity<ResponseStructure<Enrollment>>(response, HttpStatus.OK);
			}
			else
			{
				throw new IdNotFoundException();
			}
			
		}
		
}
