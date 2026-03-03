# Contributing to Student Course Enrollment System

Thank you for considering contributing to this project! Here's how to get started.

## Code of Conduct

Be respectful and professional when interacting with others in the project.

## How to Contribute

### 1. Fork and Clone
```bash
git clone https://github.com/YOUR_USERNAME/Student-Course-Enrollment-Project.git
cd Student-Course-Enrollment-Project
```

### 2. Create a Feature Branch
```bash
git checkout -b feature/your-feature-name
```

Use descriptive branch names:
- `feature/add-notification-system`
- `fix/enrollment-validation-bug`
- `docs/update-api-documentation`

### 3. Make Your Changes

#### Backend Changes
- Follow Spring Boot conventions
- Use meaningful variable and method names
- Add comments for complex logic
- Unit test your code

```bash
cd "StudentEnrollment Backend"
mvn test
```

#### Frontend Changes
- Follow React best practices
- Use functional components with hooks
- Keep components focused and reusable
- Run linter

```bash
cd "StudentEnrollment Frontend"
npm run lint
```

### 4. Commit Your Changes

Write clear, concise commit messages:
```bash
git commit -m "feat: add email verification for student signup"
git commit -m "fix: correct enrollment capacity validation"
git commit -m "docs: update API documentation"
```

Use conventional commit format:
- `feat:` - New feature
- `fix:` - Bug fix
- `docs:` - Documentation
- `style:` - Code style changes
- `refactor:` - Code refactoring
- `test:` - Adding or updating tests
- `chore:` - Build process or dependencies

### 5. Push and Create Pull Request
```bash
git push origin feature/your-feature-name
```

Then open a Pull Request on GitHub with:
- Clear title describing the change
- Description of what was changed and why
- References to related issues (if any)
- Screenshots for UI changes

## Development Guidelines

### Code Standards
- **Java**: Follow Google Java Style Guide
- **JavaScript/React**: Use ESLint rules defined in project
- **All**: Keep code DRY (Don't Repeat Yourself)

### Testing Requirements
- Aim for >70% code coverage
- Write tests for bug fixes
- Write tests for new features

### Documentation
- Update README.md if adding new features
- Add JSDoc comments to Java methods
- Document API changes in `api_endpoints.txt`
- Update configuration examples if needed

## Reporting Issues

When reporting a bug, please include:
1. Clear, descriptive title
2. Steps to reproduce
3. Expected behavior
4. Actual behavior
5. Environment details (OS, browser, Java version, etc.)
6. Screenshots if applicable

## Pull Request Process

1. Ensure all tests pass: `mvn test` (backend) and `npm run lint` (frontend)
2. Update documentation as needed
3. Rebase on latest main branch
4. Request review from maintainers
5. Address feedback and push updates
6. Maintainers will merge when approved

## Questions?

- Open an Issue for questions
- Check existing documentation first
- Use GitHub Discussions if available

---

Thank you for contributing! 🎉
