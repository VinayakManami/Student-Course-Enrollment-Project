package com.example.enrollment.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.enrollment.dto.EnrollmentRequest;
import com.example.enrollment.dto.EnrollmentResponse;
import com.example.enrollment.exception.CourseFullException;
import com.example.enrollment.exception.ResourceNotFoundException;
import com.example.enrollment.model.Course;
import com.example.enrollment.model.Enrollment;
import com.example.enrollment.repository.CourseRepository;
import com.example.enrollment.repository.EnrollmentRepository;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public EnrollmentResponse enrollStudent(EnrollmentRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + request.getCourseId()));

        if (course.getAvailableSeats() <= 0) {
            throw new CourseFullException("Course is full. No available seats for: " + course.getCourseName());
        }

        // Check if already enrolled
        var existingEnrollment = enrollmentRepository
                .findByRegistrationNumberAndCourseIdAndStatus(request.getRegistrationNumber(), request.getCourseId(), "ACTIVE");
        if (existingEnrollment.isPresent()) {
            throw new RuntimeException("Student is already enrolled in this course");
        }

        // Update course available seats
        course.setAvailableSeats(course.getAvailableSeats() - 1);
        courseRepository.save(course);

        // Create enrollment
        Enrollment enrollment = new Enrollment(
                request.getRegistrationNumber(),
                request.getCourseId(),
                LocalDateTime.now(),
                "ACTIVE");
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        return mapToResponse(savedEnrollment, course.getCourseName(), course.getCourseCode());
    }

    public EnrollmentResponse dropCourse(String registrationNumber, String courseId) {
        Enrollment enrollment = enrollmentRepository
                .findByRegistrationNumberAndCourseIdAndStatus(registrationNumber, courseId, "ACTIVE")
                .orElseThrow(() -> new ResourceNotFoundException("No active enrollment found for student: " + registrationNumber + " in course: " + courseId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found for this enrollment"));

        // Update enrollment status
        enrollment.setStatus("DROPPED");
        enrollmentRepository.save(enrollment);

        // Restore course available seats
        course.setAvailableSeats(course.getAvailableSeats() + 1);
        courseRepository.save(course);

        return mapToResponse(enrollment, course.getCourseName(), course.getCourseCode());
    }

    public List<EnrollmentResponse> getStudentEnrollments(String registrationNumber) {
        List<Enrollment> enrollments = enrollmentRepository.findByRegistrationNumber(registrationNumber);
        return enrollments.stream().map(e -> {
            Course course = courseRepository.findById(e.getCourseId()).orElse(null);
            String courseName = course != null ? course.getCourseName() : "Unknown";
            String courseCode = course != null ? course.getCourseCode() : "Unknown";
            return mapToResponse(e, courseName, courseCode);
        }).toList();
    }

    public List<EnrollmentResponse> getCourseEnrollments(String courseId) {
        List<Enrollment> enrollments = enrollmentRepository.findByCourseId(courseId);
        Course course = courseRepository.findById(courseId).orElse(null);
        String courseName = course != null ? course.getCourseName() : "Unknown";
        String courseCode = course != null ? course.getCourseCode() : "Unknown";
        
        return enrollments.stream()
                .map(e -> mapToResponse(e, courseName, courseCode))
                .toList();
    }

    public List<EnrollmentResponse> getAllEnrollments() {
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        return enrollments.stream().map(e -> {
            Course course = courseRepository.findById(e.getCourseId()).orElse(null);
            String courseName = course != null ? course.getCourseName() : "Unknown";
            String courseCode = course != null ? course.getCourseCode() : "Unknown";
            return mapToResponse(e, courseName, courseCode);
        }).toList();
    }

    private EnrollmentResponse mapToResponse(Enrollment enrollment, String courseName, String courseCode) {
        return new EnrollmentResponse(
                enrollment.getId(),
                enrollment.getRegistrationNumber(),
                enrollment.getCourseId(),
                courseName,
                courseCode,
                enrollment.getEnrollmentDate(),
                enrollment.getStatus()
        );
    }
}
