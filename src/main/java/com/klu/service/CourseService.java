package com.klu.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.klu.entity.Course;
import com.klu.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course addCourse(Course course) {
        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return repository.findById(id);
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        Course existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        existing.setTitle(updatedCourse.getTitle());
        existing.setDuration(updatedCourse.getDuration());
        existing.setFee(updatedCourse.getFee());

        return repository.save(existing);
    }

    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }

    public List<Course> searchByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}