package com.example.enrollment.repository;

import com.example.enrollment.model.Enrollment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends MongoRepository<Enrollment, String> {
    Optional<Enrollment> findByRegistrationNumberAndCourseIdAndStatus(String registrationNumber, String courseId, String status);
    List<Enrollment> findByRegistrationNumber(String registrationNumber);
    List<Enrollment> findByCourseId(String courseId);
}
