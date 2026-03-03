import axios from 'axios';

const API_BASE_URL = 'http://localhost:8082/api';

const api = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

export const studentService = {
    getAllStudents: () => api.get('/students'),
    getStudentById: (id) => api.get(`/students/${id}`),
    addStudent: (student) => api.post('/students', student),
    updateStudent: (id, student) => api.put(`/students/${id}`, student),
    deleteStudent: (id) => api.delete(`/students/${id}`),
};

export const courseService = {
    getAllCourses: () => api.get('/courses'),
    getAvailableCourses: () => api.get('/courses/available'),
    addCourse: (course) => api.post('/courses', course),
    getCourseById: (id) => api.get(`/courses/${id}`),
    updateCourse: (id, course) => api.put(`/courses/${id}`, course),
    deleteCourse: (id) => api.delete(`/courses/${id}`),
};

export const enrollmentService = {
    enrollStudent: (enrollmentData) => api.post('/enrollments/enroll', enrollmentData),
    dropCourse: (registrationNumber, courseId) => api.post(`/enrollments/drop/${registrationNumber}/${courseId}`),
    getStudentEnrollments: (registrationNumber) => api.get(`/enrollments/student/${registrationNumber}`),
    getCourseEnrollments: (courseId) => api.get(`/enrollments/course/${courseId}`),
    getAllEnrollments: () => api.get('/enrollments'),
};

export default api;
