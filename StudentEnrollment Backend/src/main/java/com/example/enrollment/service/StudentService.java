package com.example.enrollment.service;

import com.example.enrollment.model.Student;
import com.example.enrollment.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.enrollment.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student getStudentByRegNumber(String regNumber) {
        return studentRepository.findByRegistrationNumber(regNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with registration number: " + regNumber));
    }

    public Student updateStudent(String id, Student student) {
        Student existingStudent = getStudentById(id);
        existingStudent.setStudentName(student.getStudentName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setPhone(student.getPhone());
        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(String id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }
}
