
package com.course.enrollerment.system.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.course.enrollerment.system.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> 
{
	
	List<Course> findCourseByInstructorId(int instructorId);
	
	@Query("SELECT c.id FROM Course c WHERE c.instructor.id=?1")
	List<Integer> findCourseIdByInstructorID(int instructorId);
 }

