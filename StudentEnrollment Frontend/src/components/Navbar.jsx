import { Link } from 'react-router-dom';
import { Navbar as BSNavbar, Container, Nav } from 'react-bootstrap';

export default function Navbar() {
  return (
    <BSNavbar expand="lg" sticky="top" className="navbar-gradient">
      <Container>
        <BSNavbar.Brand as={Link} to="/" className="fw-bold text-white">
          <i className="bi bi-book"></i> Student Enrollment
        </BSNavbar.Brand>
        <BSNavbar.Toggle aria-controls="basic-navbar-nav" className="bg-light" />
        <BSNavbar.Collapse id="basic-navbar-nav">
          <Nav className="ms-auto">
            <Nav.Link as={Link} to="/">Dashboard</Nav.Link>
            <Nav.Link as={Link} to="/students">Students</Nav.Link>
            <Nav.Link as={Link} to="/courses">Courses</Nav.Link>
            <Nav.Link as={Link} to="/enrollments">Enrollments</Nav.Link>
          </Nav>
        </BSNavbar.Collapse>
      </Container>
    </BSNavbar>
  );
}
