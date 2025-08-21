package com.surfclub.services;

import com.surfclub.entities.Course;
import com.surfclub.repositories.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Course save(Course course) {
        return courseRepository.save(course);
    }

    // ✅ Récupérer les cours d’un moniteur spécifique
    public List<Course> findByMoniteurId(Long moniteurId) {
        return courseRepository.findByMoniteurId(moniteurId);
    }

    // ✅ Récupérer un cours par ID
    public Course findById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    // ✅ Supprimer un cours
    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}
