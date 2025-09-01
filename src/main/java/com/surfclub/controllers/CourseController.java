package com.surfclub.controllers;

import java.util.List;
import java.util.Map;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.surfclub.entities.Course;
import com.surfclub.repositories.CourseRepository;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*") // ✅ pour autoriser Flutter
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    // ✅ GET all courses
    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // ✅ GET course by ID
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        Optional<Course> course = courseRepository.findById(id);
        return course.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }

    // ✅ GET courses by moniteur ID
    @GetMapping("/moniteur/{moniteurId}")
    public List<Course> getCoursesByMoniteur(@PathVariable Long moniteurId) {
        return courseRepository.findByMoniteurId(moniteurId);
    }

    // ✅ POST new course
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }

    // ✅ PUT update course complet
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course updatedCourse) {
        return courseRepository.findById(id)
                .map(course -> {
                    course.setDate(updatedCourse.getDate());
                    course.setMoniteur(updatedCourse.getMoniteur());
                    course.setClient(updatedCourse.getClient());
                    course.setStatus(updatedCourse.getStatus());
                    course.setActivity(updatedCourse.getActivity());
                    courseRepository.save(course);
                    return ResponseEntity.ok(course);
                })
                .orElse(ResponseEntity.notFound().build());
    }

 @PutMapping("/{id}/status")
public ResponseEntity<Course> updateCourseStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
    String newStatus = request.get("status"); // ex: "CONFIRME"

    try {
        Course.Status statusEnum = Course.Status.valueOf(newStatus.toUpperCase()); // conversion String → Enum
        return courseRepository.findById(id)
                .map(course -> {
                    course.setStatus(statusEnum);
                    courseRepository.save(course);
                    return ResponseEntity.ok(course);
                })
                .orElse(ResponseEntity.notFound().build());
    } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().build(); // si la valeur n’est pas EN_ATTENTE | CONFIRME | ANNULE
    }
}




    // ✅ DELETE course
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        return courseRepository.findById(id)
                .map(course -> {
                    courseRepository.delete(course);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
