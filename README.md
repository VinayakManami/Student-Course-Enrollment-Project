# Student Course Enrollment System 📚

A full-stack web application for managing student course enrollments with a Spring Boot backend and React frontend.

## 🏗️ Project Structure

```
Student-Course-Enrollment-Project/
├── StudentEnrollment Backend/    # Spring Boot REST API
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/enrollment/
│   │   │   │   ├── controller/      # REST endpoints
│   │   │   │   ├── service/         # Business logic
│   │   │   │   ├── repository/      # Data access
│   │   │   │   ├── model/           # Entity models
│   │   │   │   ├── dto/             # Data transfer objects
│   │   │   │   └── exception/       # Custom exceptions
│   │   │   └── resources/           # Configuration files
│   │   └── test/                    # Unit tests
│   └── pom.xml                      # Maven configuration
│
├── StudentEnrollment Frontend/   # React + Vite UI
│   ├── src/
│   │   ├── components/              # Reusable components
│   │   ├── pages/                   # Page components
│   │   └── services/                # API integration
│   ├── package.json                 # npm dependencies
│   └── vite.config.js               # Vite configuration
│
└── README.md                         # This file
```

## 🚀 Features

- **Student Management**: Create, read, update, and delete student records
- **Course Management**: View and manage available courses
- **Enrollment System**: Enroll students in courses with capacity validation
- **Responsive UI**: Clean, user-friendly interface built with React Bootstrap
- **RESTful API**: Well-structured Spring Boot API endpoints
- **MongoDB Integration**: Persistent data storage

## 📋 Prerequisites

- **Java**: JDK 17 or higher
- **Node.js**: v14 or higher
- **MongoDB**: v4.0 or higher (running on localhost:27017)
- **Maven**: 3.6 or higher
- **npm** or **yarn**

## 🔧 Backend Setup

### 1. Navigate to backend directory
```bash
cd "StudentEnrollment Backend"
```

### 2. Configure MongoDB Connection
Edit `src/main/resources/application.properties`:
```properties
spring.mongodb.uri=mongodb://localhost:27017/studentenrollment_db
server.port=8082
```

### 3. Build the project
```bash
mvn clean install
```

### 4. Run the application
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8082/api`

## 🎨 Frontend Setup

### 1. Navigate to frontend directory
```bash
cd "StudentEnrollment Frontend"
```

### 2. Install dependencies
```bash
npm install
```

### 3. Development Server
```bash
npm run dev
```

### 4. Build for Production
```bash
npm run build
```

### 5. Lint Check
```bash
npm run lint
```

The application will be available at `http://localhost:5173` (default Vite port)

## 📡 API Endpoints

### Base URL: `http://localhost:8082/api`

#### Students
- `GET /students` - Get all students
- `GET /students/{id}` - Get student by ID
- `POST /students` - Create new student
- `PUT /students/{id}` - Update student
- `DELETE /students/{id}` - Delete student

#### Courses
- `GET /courses` - Get all courses
- `GET /courses/{id}` - Get course by ID
- `POST /courses` - Create new course
- `PUT /courses/{id}` - Update course
- `DELETE /courses/{id}` - Delete course

#### Enrollments
- `GET /enrollments` - Get all enrollments
- `GET /enrollments/{id}` - Get enrollment by ID
- `POST /enrollments` - Create new enrollment
- `DELETE /enrollments/{id}` - Delete enrollment

See `StudentEnrollment Backend/api_endpoints.txt` for detailed API documentation.

## 🛠️ Technologies Used

### Backend
- **Spring Boot 4.0.3** - Java framework
- **Spring Data MongoDB** - Data persistence
- **Maven** - Build tool
- **Java 17** - Programming language

### Frontend
- **React 19.2** - UI library
- **Vite 7.3** - Build tool
- **React Router 7.13** - Routing
- **Axios 1.13** - HTTP client
- **React Bootstrap 2.10** - Bootstrap components
- **Bootstrap 5.3** - CSS framework

## 📦 Project Dependencies

All dependencies are defined in:
- Backend: `StudentEnrollment Backend/pom.xml`
- Frontend: `StudentEnrollment Frontend/package.json`

## 🧪 Testing

### Backend Tests
```bash
cd "StudentEnrollment Backend"
mvn test
```

### Frontend Tests
```bash
cd "StudentEnrollment Frontend"
npm run test
```

## 📝 Environment Configuration

Create `.env` files for environment-specific configuration (not committed to Git):

**Frontend `.env`:**
```
VITE_API_BASE_URL=http://localhost:8082/api
```

**Backend `application-dev.properties`:**
```
spring.mongodb.uri=mongodb://localhost:27017/studentenrollment_db
spring.jpa.hibernate.ddl-auto=create-drop
logging.level.root=DEBUG
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/YourFeature`)
3. Commit your changes (`git commit -m 'Add YourFeature'`)
4. Push to the branch (`git push origin feature/YourFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Vinayak** - Student Course Enrollment Project

## 📫 Support

For issues, questions, or suggestions, please open an [Issue](../../issues) on GitHub.

---

**Last Updated**: March 2026
