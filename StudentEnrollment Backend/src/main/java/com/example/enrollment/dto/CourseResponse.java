package com.example.enrollment.dto;

public class CourseResponse {
    private String id;
    private String courseCode;
    private String courseName;
    private int capacity;
    private int availableSeats;
    private String instructor;

    public CourseResponse(String id, String courseCode, String courseName, int capacity, int availableSeats, String instructor) {
        this.id = id;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.capacity = capacity;
        this.availableSeats = availableSeats;
        this.instructor = instructor;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
}
