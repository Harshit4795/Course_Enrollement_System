package com.course.enrollerment.system.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.course.enrollerment.system.dto.StudentResponse;
import com.course.enrollerment.system.entity.Instructor;
import com.course.enrollerment.system.entity.Student;
import com.course.enrollerment.system.exception.*;
import com.course.enrollerment.system.repository.CourseRepository;
import com.course.enrollerment.system.repository.EnrollmentRepository;
import com.course.enrollerment.system.repository.InstructorRepository;
import com.course.enrollerment.system.response.ResponseStructure;
@Service
public class InstructorServices 
{
	@Autowired
	private InstructorRepository instructorRep;
	
	@Autowired
	private CourseRepository courseRep;
	
	@Autowired
	private EnrollmentRepository enrollmentRep;
	
	//Insert the record
	public ResponseEntity<ResponseStructure<Instructor>> saveRecord(Instructor instructor)
	{
		ResponseStructure<Instructor> response =new ResponseStructure<Instructor>();
		instructorRep.save(instructor);
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Instructor saved successFully");
		response.setData(instructor);
		return new ResponseEntity<ResponseStructure<Instructor>>(response, HttpStatus.CREATED);
	}
	
	//Get the record
	public ResponseEntity<ResponseStructure<List<Instructor>>> getAll()
	{
		ResponseStructure<List<Instructor>> response =new ResponseStructure<List<Instructor>>();
		List<Instructor> list=instructorRep.findAll();
		if(list.isEmpty())
		{
			throw new RecordNotPresentException();
			
		}
		
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Instructor is present");
		response.setData(list);
		return new ResponseEntity<ResponseStructure<List<Instructor>>>(response, HttpStatus.OK);
	}
	
	//Get the record by id
	public ResponseEntity<ResponseStructure<Instructor>> getById(int id)
	{
		ResponseStructure<Instructor> response =new ResponseStructure<Instructor>();
		Optional<Instructor> opt=instructorRep.findById(id);
		
		if(opt.isPresent())
		{
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Instructor is present");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Instructor>>(response, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
		
	}
	
	//Get Student by Instructor id
	public ResponseEntity<ResponseStructure<List<StudentResponse>>> getStudentByInstructorId(int instructorId)
	{
		List<Integer> courseId=courseRep.findCourseIdByInstructorID(instructorId);
		if(courseId.isEmpty())
		{
			throw new IdNotFoundException();
		}
		
		List<Student> students=enrollmentRep.findStudentByCourseId(courseId);
		if(students.isEmpty()) 
		{
			throw new IdNotFoundException();
		}
		
		ResponseStructure<List<StudentResponse>> response=new ResponseStructure<List<StudentResponse>>();
		
		List<StudentResponse> studentResponse= students.stream()
				.map(student->{
					StudentResponse studentResp=new StudentResponse();
					studentResp.setId(student.getId());
					studentResp.setName(student.getName());
					studentResp.setEmail(student.getEmail());
					return studentResp;
					
				}).toList();
		
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Students fetched successfully for the instructor");
		response.setData(studentResponse);
		return new ResponseEntity<>(response, HttpStatus.OK);
		
	}
	
	//Update the record
	public ResponseEntity<ResponseStructure<Instructor>> updateById( Instructor instructor,int id)
	{
		ResponseStructure<Instructor> response =new ResponseStructure<Instructor>();
		Optional<Instructor> opt=instructorRep.findById(id);
		
		if(opt.isPresent())
		{
			Instructor setInstructor = opt.get();
			
			setInstructor.setName(instructor.getName());
			setInstructor.setEmail(instructor.getEmail());
			setInstructor.setSpecialization(instructor.getSpecialization());
			setInstructor.setCourses(instructor.getCourses());
			
			Instructor saveInst=instructorRep.save(setInstructor);
			
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Instructor record updated successfully");
			response.setData(saveInst);
			return new ResponseEntity<ResponseStructure<Instructor>>(response, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
		
	}
	
	//Delete the record
	public ResponseEntity<ResponseStructure<Instructor>> delete()
	{
		ResponseStructure<Instructor> response =new ResponseStructure<Instructor>();
		instructorRep.deleteAll();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All instructor record deleted Successfully");
		return new ResponseEntity<ResponseStructure<Instructor>>(response, HttpStatus.OK);
	}
	
	//Delete the record by id
	public ResponseEntity<ResponseStructure<Instructor>> deleteById(int id)
	{
		ResponseStructure<Instructor> response =new ResponseStructure<Instructor>();
		Optional<Instructor> opt=instructorRep.findById(id);
		
		if(opt.isPresent())
		{
			instructorRep.delete(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Instructor record deleted successfully");
			return new ResponseEntity<ResponseStructure<Instructor>>(response, HttpStatus.OK);
		}
		else
		{
			throw new IdNotFoundException();
		}
	}
	
}
