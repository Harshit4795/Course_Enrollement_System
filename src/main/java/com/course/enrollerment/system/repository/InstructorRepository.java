package com.course.enrollerment.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.enrollerment.system.entity.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Integer> 
{

}
