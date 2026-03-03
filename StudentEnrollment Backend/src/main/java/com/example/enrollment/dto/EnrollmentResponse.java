package com.example.enrollment.dto;

import java.time.LocalDateTime;

public class EnrollmentResponse {
    private String id;
    private String registrationNumber;
    private String courseId;
    private String courseName;
    private String courseCode;
    private LocalDateTime enrollmentDate;
    private String status;

    public EnrollmentResponse(String id, String registrationNumber, String courseId, String courseName,
                             String courseCode, LocalDateTime enrollmentDate, String status) {
        this.id = id;
        this.registrationNumber = registrationNumber;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public LocalDateTime getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDateTime enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
