package com.course.enrollerment.system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.entity.Enrollment;
import com.course.enrollerment.system.entity.Student;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer>
{
	List<Enrollment> findEnrollmentByStudentId(int studentId);
	
	@Query("SELECT DISTINCT e.student FROM Enrollment e WHERE e.course.id IN ?1")
	List<Student> findStudentByCourseId(List<Integer> courseId);
	
	@Query("SELECT e.course FROM Enrollment e WHERE e.student.id=?1")
	List<Course> findCourseByStudentId(int studentId);
}
