package com.example.enrollment.controller;

import com.example.enrollment.dto.EnrollmentRequest;
import com.example.enrollment.dto.EnrollmentResponse;
import com.example.enrollment.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/enroll")
    public ResponseEntity<EnrollmentResponse> enrollStudent(@RequestBody EnrollmentRequest request) {
        return ResponseEntity.ok(enrollmentService.enrollStudent(request));
    }

    @PostMapping("/drop/{registrationNumber}/{courseId}")
    public ResponseEntity<EnrollmentResponse> dropCourse(@PathVariable String registrationNumber, @PathVariable String courseId) {
        return ResponseEntity.ok(enrollmentService.dropCourse(registrationNumber, courseId));
    }

    @GetMapping("/student/{registrationNumber}")
    public ResponseEntity<List<EnrollmentResponse>> getStudentEnrollments(@PathVariable String registrationNumber) {
        return ResponseEntity.ok(enrollmentService.getStudentEnrollments(registrationNumber));
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<EnrollmentResponse>> getCourseEnrollments(@PathVariable String courseId) {
        return ResponseEntity.ok(enrollmentService.getCourseEnrollments(courseId));
    }

    @GetMapping
    public ResponseEntity<List<EnrollmentResponse>> getAllEnrollments() {
        return ResponseEntity.ok(enrollmentService.getAllEnrollments());
    }
}
