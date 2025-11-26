package com.course.enrollerment.system.services;

import java.util.Collection;
import java.util.List;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.course.enrollerment.system.dto.CourseDto;
import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.entity.Student;
import com.course.enrollerment.system.exception.*;
import com.course.enrollerment.system.repository.CourseRepository;
import com.course.enrollerment.system.repository.EnrollmentRepository;
import com.course.enrollerment.system.repository.StudentRepository;
import com.course.enrollerment.system.response.ResponseStructure;

@Service
public class StudentService 
{
	@Autowired
	private StudentRepository studentRep;
	@Autowired
	private EnrollmentRepository enrolRep;
	//save the data 
	public ResponseEntity<ResponseStructure<Student>> SaveData(Student student)
	{
		ResponseStructure<Student> response=new ResponseStructure<Student>();
		studentRep.save(student);
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Success");
		response.setData(student);
		return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.CREATED);
	}
	
	//get the all data 
	public ResponseEntity<ResponseStructure<List<Student>>> getData()
	{
		ResponseStructure<List<Student>> response=new ResponseStructure<List<Student>>();
		List<Student> list=studentRep.findAll();
		if(list.size()!=0)
		{
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record is present");
			response.setData(list);
			return new ResponseEntity<ResponseStructure<List<Student>>>(response,HttpStatus.OK);
		}
		else
		{
			throw new RecordNotPresentException();
		}
	}
	
	//update the record
	public  ResponseEntity<ResponseStructure<Student>> updateRecord(Student student, int id)
	{
		ResponseStructure<Student> response=new ResponseStructure<Student>();
		Optional<Student> opt=studentRep.findById(id);
		if(opt.isPresent())
		{
			Student setStudent=opt.get();
			setStudent.setName(student.getName());
			setStudent.setEmail(student.getEmail());
			setStudent.setDob(student.getDob());
			
			studentRep.save(setStudent);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record is update");
			response.setData(setStudent);
			return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.OK);
		}
		else 
		{
			throw new IdNotFoundException();
		}
	}
	
	//get the data by id 
	public ResponseEntity<ResponseStructure<Student>> getById(int id)
	{
		ResponseStructure<Student> response=new ResponseStructure<Student>();
		Optional<Student> opt=studentRep.findById(id);
		if(opt.isPresent())
		{
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Id is present");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
	}
	//Get course by student id
		public ResponseEntity<ResponseStructure<List<CourseDto>>> getCourseByStudentId(int id) 
		{
			ResponseStructure<List<CourseDto>> response=new ResponseStructure<List<CourseDto>>();
			List<Course> courses=enrolRep.findCourseByStudentId(id);
			if(courses.isEmpty())
			{
				throw new IdNotFoundException();
			}
			
			List<CourseDto> courseResponse= courses.stream()
				.map(course->{
					CourseDto courseResp=new CourseDto();
					courseResp.setTitle(course.getTitle());
					courseResp.setDuration(course.getDuration());
					return courseResp;
									
				})
					.toList();
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("course found successfully");
			response.setData(courseResponse);
			return new ResponseEntity<>(response,HttpStatus.OK);
			
		}
		
	//delete the all record
	public ResponseEntity<ResponseStructure<String>> deleteAllData() 
	{
	    ResponseStructure<String> response = new ResponseStructure<>();
	    studentRep.deleteAll();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("All student records have been deleted.");
	    return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
	}

	
	//delete the record by id  
	public ResponseEntity<ResponseStructure<Student>> deleteById(int id)
	{
		ResponseStructure<Student> response=new ResponseStructure<Student>();
		Optional<Student> opt=studentRep.findById(id);
		if(opt.isPresent())
		{
			studentRep.deleteById(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record is delete");
			return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
	}
	
	
	
}
