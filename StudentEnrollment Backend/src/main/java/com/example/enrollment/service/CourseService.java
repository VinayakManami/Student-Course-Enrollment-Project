package com.example.enrollment.service;

import com.example.enrollment.model.Course;
import com.example.enrollment.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.enrollment.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(String id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public Course getCourseByCourseCode(String courseCode) {
        return courseRepository.findByCourseCode(courseCode)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with code: " + courseCode));
    }

    public List<Course> getAvailableCourses() {
        return courseRepository.findAll().stream()
                .filter(course -> course.getAvailableSeats() > 0)
                .toList();
    }

    public Course updateCourse(String id, Course course) {
        Course existingCourse = getCourseById(id);
        existingCourse.setCourseName(course.getCourseName());
        existingCourse.setCapacity(course.getCapacity());
        existingCourse.setAvailableSeats(course.getAvailableSeats());
        existingCourse.setInstructor(course.getInstructor());
        return courseRepository.save(existingCourse);
    }

    public void deleteCourse(String id) {
        Course course = getCourseById(id);
        courseRepository.delete(course);
    }

    public void updateAvailableSeats(String courseId, int newCount) {
        Course course = getCourseById(courseId);
        course.setAvailableSeats(newCount);
        courseRepository.save(course);
    }
}
