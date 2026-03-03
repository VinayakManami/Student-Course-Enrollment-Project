import { Container, Row, Col } from 'react-bootstrap';

export default function Footer() {
  return (
    <footer className="footer-gradient text-white py-4 mt-5">
      <Container>
        <Row>
          <Col md={6}>
            <h6>Student Enrollment System</h6>
            <p>Manage student course enrollments efficiently</p>
          </Col>
          <Col md={6} className="text-md-end">
            <p>&copy; 2026 Student Enrollment. All rights reserved.</p>
          </Col>
        </Row>
      </Container>
    </footer>
  );
}
