# Feedback Collection Management System – Backend

A Spring Boot REST API for managing user authentication and feedback submissions. The application uses MongoDB Atlas for data storage and JWT-based authentication with role-based authorization.

## GitHub Repository

[Feedback Collection Management – Backend](https://github.com/vishal20-09/feedback-collection-management-backend)

## Live Backend

**Render URL:**  
https://feedback-collection-management-backend.onrender.com

**API Base URL:**
```text
https://feedback-collection-management-backend.onrender.com/api
```

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring Security
- Spring Data MongoDB
- MongoDB Atlas
- JWT Authentication
- Maven
- Bean Validation
- Swagger / OpenAPI

## Features

- User registration and login
- JWT-based authentication
- Role-based authorization (USER and ADMIN)
- Password encryption using BCrypt
- MongoDB database integration
- Submit feedback
- View personal feedback
- Update feedback within 15 minutes of submission
- Admin access to all feedback
- Protected REST API endpoints
- CSRF protection

## User Roles

| Role | Permissions |
|---|---|
| USER | Register, login, view profile, submit feedback, view own feedback, edit own feedback within 15 minutes |
| ADMIN | Login, access admin dashboard endpoints, view all feedback and individual feedback |

## API Endpoints

All endpoints use the following base URL:

```text
https://feedback-collection-management-backend.onrender.com/api
```

### 1. Authentication APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/auth/register` | Register a new user | Public |
| POST | `/auth/login` | Login and receive JWT token | Public |
| GET | `/users/me` | Get current authenticated user's profile | USER |
 
### 2. CSRF API

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/csrf` | Retrieve CSRF token for protected requests | Public |

For state-changing requests, the frontend obtains a CSRF token and sends it using the `X-XSRF-TOKEN` header.

### 3. Feedback APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/feedback` | Submit new feedback | USER |
| GET | `/feedback/my` | Get feedback submitted by the logged-in user | USER |
| PUT | `/feedback/{id}` | Update own feedback within 15 minutes | USER |

### 4. Admin APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | `/admin/check` | Check admin access | ADMIN |
| GET | `/admin/feedback` | Retrieve all feedback | ADMIN |
| GET | `/admin/feedback/{id}` | Retrieve feedback by ID | ADMIN |

### Example API URLs

```text
POST https://feedback-collection-management-backend.onrender.com/api/auth/register

POST https://feedback-collection-management-backend.onrender.com/api/auth/login

GET https://feedback-collection-management-backend.onrender.com/api/users/me

GET https://feedback-collection-management-backend.onrender.com/api/feedback/my

POST https://feedback-collection-management-backend.onrender.com/api/feedback

PUT https://feedback-collection-management-backend.onrender.com/api/feedback/{id}

GET https://feedback-collection-management-backend.onrender.com/api/admin/check

GET https://feedback-collection-management-backend.onrender.com/api/admin/feedback

GET https://feedback-collection-management-backend.onrender.com/api/admin/feedback/{id}

GET https://feedback-collection-management-backend.onrender.com/api/csrf
```

## Database

**Database:** MongoDB Atlas

Main collections:

- `users` – Stores user account information, roles and encrypted passwords.
- `feedback` – Stores feedback submitted by users.

## Environment Variables

Configure the following environment variables before running the application:

```env
MONGODB_URI=your_mongodb_atlas_connection_string
JWT_SECRET=your_jwt_secret
```

Never commit actual credentials, JWT secrets or `.env` files to GitHub.

## Running the Project Locally

### Prerequisites

- Java JDK 21
- Git
- MongoDB Atlas account
- IDE such as VS Code or IntelliJ IDEA

### Step 1: Clone the repository

```bash
git clone https://github.com/vishal20-09/feedback-collection-management-backend.git
```

### Step 2: Navigate to the project

```bash
cd feedback-collection-management-backend
```

### Step 3: Configure environment variables

Set `MONGODB_URI` and `JWT_SECRET` in your environment.

### Step 4: Run the application

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 5: Access the application

```text
http://localhost:8080
```

## Swagger API Documentation

Swagger UI:

http://localhost:8080/swagger-ui/index.html

OpenAPI JSON:

http://localhost:8080/v3/api-docs

## Testing

API endpoints can be tested using Postman.

Test:
- User registration and login
- JWT authentication
- Role-based authorization
- Feedback submission and retrieval
- Feedback editing restrictions
- Admin access restrictions

## Deployment

The backend is deployed using Render and connects to MongoDB Atlas.

**Live Backend:**  
https://feedback-collection-management-backend.onrender.com

## Security

- JWT-based authentication
- BCrypt password hashing
- Role-based endpoint authorization
- CSRF protection
- CORS configuration
- Environment-based secrets and database credentials

## Author

Developed as part of a Java Full Stack Development project.