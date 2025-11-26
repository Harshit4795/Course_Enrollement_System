package com.course.enrollerment.system.services;

import java.util.List;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.course.enrollerment.system.dto.CourseDto;
import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.entity.Instructor;
import com.course.enrollerment.system.exception.*;
import com.course.enrollerment.system.repository.CourseRepository;
import com.course.enrollerment.system.repository.InstructorRepository;
import com.course.enrollerment.system.response.ResponseStructure;

@Service
public class CourseServices 
{
	@Autowired
	private CourseRepository courseRep;
	
	@Autowired
	private InstructorRepository instructorRep;
	//Insert the record
	public ResponseEntity<ResponseStructure<Course>> saveRecord(CourseDto courseDto)
	{
		
		Instructor instructor = instructorRep.findById(courseDto.getInstructorId()).orElseThrow(()->new IdNotFoundException());
		
		Course course=new Course();
		course.setTitle(courseDto.getTitle());
		course.setDuration(courseDto.getDuration());
		course.setInstructor(instructor);
		
		Course save=courseRep.save(course);
		
		ResponseStructure<Course> response =new ResponseStructure<Course>();
		
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Course saved Successfully");
		response.setData(save);
		
		return new ResponseEntity<ResponseStructure<Course>>(response, HttpStatus.CREATED);
	}
	
	//Get the record
	public ResponseEntity<ResponseStructure<List<Course>>> getRecord()
	{
		ResponseStructure<List<Course>> response =new ResponseStructure<List<Course>>();
		List<Course> list=courseRep.findAll();
		if(list.size()!=0)
		{
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Course is present");
			response.setData(list);
			return new ResponseEntity<ResponseStructure<List<Course>>>(response, HttpStatus.OK);
		}
		else
		{
			throw new RecordNotPresentException();
		}
	}
	
	//Get the record by id
	public ResponseEntity<ResponseStructure<Course>> getById(int id)
	{
		ResponseStructure<Course> response =new ResponseStructure<Course>();
		Optional<Course> opt=courseRep.findById(id);
		
		if(opt.isPresent())
		{
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Course is present");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Course>>(response, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
		
	}
	
	//get course by instructor id
	public ResponseEntity<ResponseStructure<List<Course>>> getCourseByInstructorId(int instructorId)
	{
		List<Course> course=courseRep.findCourseByInstructorId(instructorId);
		if(course.isEmpty())
		{
			throw new IdNotFoundException();
		}
		else
		{
			ResponseStructure<List<Course>> response=new ResponseStructure<List<Course>>();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Course is present");
			response.setData(course);
			return new ResponseEntity<ResponseStructure<List<Course>>>(response, HttpStatus.OK);
		}
	}
	
	//Update the record
	public ResponseEntity<ResponseStructure<Course>> updateById(int id, Course course)
	{
		ResponseStructure<Course> response =new ResponseStructure<Course>();
		Optional<Course> opt=courseRep.findById(id);
		
		if(opt.isPresent())
		{
			Course setCourse = opt.get();
			
			setCourse.setTitle(course.getTitle());
			setCourse.setDuration(course.getDuration());
			
			Course saveCourse=courseRep.save(setCourse);
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Course updated successfully");
			response.setData(saveCourse);
			return new ResponseEntity<ResponseStructure<Course>>(response, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
		
	}
	
	
	//Delete the record
	public ResponseEntity<ResponseStructure<Course>> delete()
	{
		ResponseStructure<Course> response =new ResponseStructure<Course>();
		courseRep.deleteAll();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All course deleted successfully");
		return new ResponseEntity<ResponseStructure<Course>>(response, HttpStatus.OK);
	}
	
	//Delete the record by id
	public ResponseEntity<ResponseStructure<Course>> deleteById(int id)
	{
		ResponseStructure<Course> response =new ResponseStructure<Course>();
		Optional<Course> opt=courseRep.findById(id);
		
		if(opt.isPresent())
		{
			courseRep.delete(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Course deleted successfully");
			return new ResponseEntity<ResponseStructure<Course>>(response, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
		
	}
	
	
}
