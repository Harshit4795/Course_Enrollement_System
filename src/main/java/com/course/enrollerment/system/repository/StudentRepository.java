package com.course.enrollerment.system.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.enrollerment.system.entity.Course;
import com.course.enrollerment.system.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>
{
}
