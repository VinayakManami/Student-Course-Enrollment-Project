import { useState, useEffect } from 'react';
import { Container, Button, Form, Table, Alert } from 'react-bootstrap';
import { enrollmentService, studentService, courseService } from '../services/api';

export default function Enrollments() {
  const [enrollments, setEnrollments] = useState([]);
  const [allEnrollments, setAllEnrollments] = useState([]);
  const [students, setStudents] = useState([]);
  const [courses, setCourses] = useState([]);
  const [selectedStudent, setSelectedStudent] = useState('');
  const [selectedCourse, setSelectedCourse] = useState('');
  const [message, setMessage] = useState('');
  const [messageType, setMessageType] = useState('');

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const studentsRes = await studentService.getAllStudents();
      setStudents(studentsRes.data);

      const coursesRes = await courseService.getAllCourses();
      setCourses(coursesRes.data);

      const enrollmentsRes = await enrollmentService.getAllEnrollments();
      setAllEnrollments(enrollmentsRes.data);
    } catch (error) {
      console.error('Error fetching data:', error);
    }
  };

  const handleEnroll = async (e) => {
    e.preventDefault();
    if (!selectedStudent || !selectedCourse) {
      setMessage('Please select both student and course');
      setMessageType('danger');
      return;
    }

    try {
      await enrollmentService.enrollStudent({
        registrationNumber: selectedStudent,
        courseId: selectedCourse,
      });
      setMessage('Student enrolled successfully!');
      setMessageType('success');
      setSelectedStudent('');
      setSelectedCourse('');
      fetchEnrollments(); // Refresh enrollments list
      fetchData(); // Refresh all enrollments
    } catch (error) {
      setMessage('Error enrolling student: ' + error.response.data.message);
      setMessageType('danger');
    }
  };

  const fetchEnrollments = async () => {
    try {
      if (selectedStudent) {
        const response = await enrollmentService.getStudentEnrollments(selectedStudent);
        setEnrollments(response.data);
      } else {
        setEnrollments([]);
      }
    } catch (error) {
      console.error('Error fetching enrollments:', error);
    }
  };

  const handleDrop = async (registrationNumber, courseId) => {
    if (window.confirm('Are you sure you want to drop this course?')) {
      try {
        await enrollmentService.dropCourse(registrationNumber, courseId);
        setMessage('Course dropped successfully!');
        setMessageType('success');
        fetchEnrollments(); // Refresh enrollments list
        fetchData(); // Refresh all enrollments
      } catch (error) {
        setMessage('Error dropping course: ' + error.response.data.message);
        setMessageType('danger');
      }
    }
  };

  const handleStudentChange = (e) => {
    setSelectedStudent(e.target.value);
  };

  useEffect(() => {
    if (selectedStudent) {
      fetchEnrollments();
    }
  }, [selectedStudent]);

  return (
    <Container className="dashboard-container">
      <h1 className="mb-4" style={{ fontWeight: '700', color: '#2d3748' }}>Enrollments</h1>

      {message && <Alert variant={messageType} onClose={() => setMessage('')} dismissible>{message}</Alert>}

      <Form onSubmit={handleEnroll} className="mb-5 p-3 border rounded" style={{ background: 'linear-gradient(135deg, rgba(102, 126, 234, 0.05) 0%, rgba(118, 75, 162, 0.05) 100%)' }}>
        <h4 style={{ color: '#667eea', marginBottom: '1.2rem' }}>Enroll Student in Course</h4>
        <Form.Group className="mb-3">
          <Form.Label>Select Student</Form.Label>
          <Form.Select
            value={selectedStudent}
            onChange={(e) => setSelectedStudent(e.target.value)}
            required
          >
            <option value="">-- Select Student --</option>
            {students.map((student) => (
              <option key={student.id} value={student.registrationNumber}>
                {student.registrationNumber} - {student.studentName}
              </option>
            ))}
          </Form.Select>
        </Form.Group>

        <Form.Group className="mb-3">
          <Form.Label>Select Course</Form.Label>
          <Form.Select
            value={selectedCourse}
            onChange={(e) => setSelectedCourse(e.target.value)}
            required
          >
            <option value="">-- Select Course --</option>
            {courses.map((course) => (
              <option key={course.id} value={course.id}>
                {course.courseCode} - {course.courseName} (Available: {course.availableSeats})
              </option>
            ))}
          </Form.Select>
        </Form.Group>

        <Button className="btn-primary-gradient" type="submit">
          Enroll
        </Button>
      </Form>

      {selectedStudent && (
        <>
          <h4 style={{ color: '#667eea', marginBottom: '1.2rem' }}>Enrollments for {selectedStudent}</h4>
          <Table striped bordered hover responsive>
            <thead style={{ background: 'linear-gradient(90deg, #667eea 0%, #764ba2 100%)', color: '#fff' }}>
              <tr>
                <th>Course Code</th>
                <th>Course Name</th>
                <th>Enrollment Date</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {enrollments.length > 0 ? (
                enrollments.map((enrollment) => (
                  <tr key={enrollment.id}>
                    <td>{enrollment.courseCode}</td>
                    <td>{enrollment.courseName}</td>
                    <td>{new Date(enrollment.enrollmentDate).toLocaleDateString()}</td>
                    <td>
                      <span className={`badge bg-${enrollment.status === 'ACTIVE' ? 'success' : 'secondary'}`}>
                        {enrollment.status}
                      </span>
                    </td>
                    <td>
                      {enrollment.status === 'ACTIVE' && (
                        <Button
                          variant="danger"
                          size="sm"
                          onClick={() => handleDrop(enrollment.registrationNumber, enrollment.courseId)}
                        >
                          Drop Course
                        </Button>
                      )}
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="5" className="text-center">No enrollments found</td>
                </tr>
              )}
            </tbody>
          </Table>
        </>
      )}

      <hr style={{ margin: '3rem 0', borderColor: '#e2e8f0' }} />

      <h4 style={{ color: '#667eea', marginBottom: '1.2rem' }}>All Enrollments</h4>
      <Table striped bordered hover responsive>
        <thead style={{ background: 'linear-gradient(90deg, #667eea 0%, #764ba2 100%)', color: '#fff' }}>
          <tr>
            <th>Registration Number</th>
            <th>Course Code</th>
            <th>Course Name</th>
            <th>Enrollment Date</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          {allEnrollments.length > 0 ? (
            allEnrollments.map((enrollment) => (
              <tr key={enrollment.id}>
                <td>{enrollment.registrationNumber}</td>
                <td>{enrollment.courseCode}</td>
                <td>{enrollment.courseName}</td>
                <td>{new Date(enrollment.enrollmentDate).toLocaleDateString()}</td>
                <td>
                  <span className={`badge bg-${enrollment.status === 'ACTIVE' ? 'success' : 'secondary'}`}>
                    {enrollment.status}
                  </span>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="5" className="text-center">No enrollments found</td>
            </tr>
          )}
        </tbody>
      </Table>
    </Container>
  );
}
