package com.surfclub.repositories;

import com.surfclub.entities.Course;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

     List<Course> findByMoniteurId(Long moniteurId);
}