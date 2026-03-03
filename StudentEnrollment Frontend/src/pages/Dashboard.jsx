import { useState, useEffect } from 'react';
import { Container, Row, Col, Card } from 'react-bootstrap';
import { studentService, courseService, enrollmentService } from '../services/api';

export default function Dashboard() {
  const [studentCount, setStudentCount] = useState(0);
  const [courseCount, setCourseCount] = useState(0);
  const [enrollmentCount, setEnrollmentCount] = useState(0);

  useEffect(() => {
    const fetchCounts = async () => {
      try {
        const studentsRes = await studentService.getAllStudents();
        setStudentCount(studentsRes.data.length);

        const coursesRes = await courseService.getAllCourses();
        setCourseCount(coursesRes.data.length);

        const allStudents = studentsRes.data;
        let total = 0;
        for (let student of allStudents) {
          try {
            const enrollRes = await enrollmentService.getStudentEnrollments(student.registrationNumber);
            total += enrollRes.data.length;
          } catch (err) {
            // Continue if no enrollments
          }
        }
        setEnrollmentCount(total);
      } catch (error) {
        console.error('Error fetching dashboard data:', error);
      }
    };

    fetchCounts();
  }, []);

  return (
    <Container className="dashboard-container">
      <h1 className="mb-4" style={{ fontWeight: '700', color: '#2d3748' }}>Dashboard</h1>
      <Row>
        <Col md={4} className="mb-4">
          <Card className="text-center card-primary-gradient">
            <Card.Body>
              <h3 style={{ fontSize: '2.5rem', marginBottom: '0.5rem' }}>{studentCount}</h3>
              <p style={{ fontSize: '1.1rem', marginBottom: '0' }}>Total Students</p>
            </Card.Body>
          </Card>
        </Col>
        <Col md={4} className="mb-4">
          <Card className="text-center card-secondary-gradient">
            <Card.Body>
              <h3 style={{ fontSize: '2.5rem', marginBottom: '0.5rem' }}>{courseCount}</h3>
              <p style={{ fontSize: '1.1rem', marginBottom: '0' }}>Total Courses</p>
            </Card.Body>
          </Card>
        </Col>
        <Col md={4} className="mb-4">
          <Card className="text-center card-light-teal">
            <Card.Body>
              <h3 style={{ fontSize: '2.5rem', marginBottom: '0.5rem' }}>{enrollmentCount}</h3>
              <p style={{ fontSize: '1.1rem', marginBottom: '0' }}>Total Enrollments</p>
            </Card.Body>
          </Card>
        </Col>
      </Row>

      <Card>
        <Card.Body>
          <h4 style={{ color: '#667eea', marginBottom: '1rem' }}>Welcome to Student Enrollment System</h4>
          <p>Manage your student information, courses, and enrollments from here.</p>
          <ul>
            <li>Use the <strong>Students</strong> page to manage student records</li>
            <li>Use the <strong>Courses</strong> page to manage available courses</li>
            <li>Use the <strong>Enrollments</strong> page to enroll students in courses</li>
          </ul>
        </Card.Body>
      </Card>
    </Container>
  );
}
