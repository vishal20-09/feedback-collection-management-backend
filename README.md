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
- Update own feedback within 15 minutes of submission
- Delete own feedback
- Feedback ownership validation
- Admin access to all feedback
- Protected REST API endpoints
- CSRF protection

## User Roles

| Role | Permissions |
|---|---|
| USER | Register, login, view profile, submit feedback, view own feedback, edit own feedback within 15 minutes, delete own feedback |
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
| DELETE | `/feedback/{id}` | Delete own feedback | USER |

**Delete Feedback functionality:**
- Only authenticated users with the USER role can access this endpoint.
- Users can delete only their own feedback.
- Deletion is not restricted by the 15-minute editing window.
- Returns HTTP `204 No Content` when deletion succeeds.
- Returns HTTP `403 Forbidden` if a user attempts to delete another user's feedback.
- Returns HTTP `404 Not Found` if the feedback does not exist.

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

DELETE https://feedback-collection-management-backend.onrender.com/api/feedback/{id}

GET https://feedback-collection-management-backend.onrender.com/api/admin/check

GET https://feedback-collection-management-backend.onrender.com/api/admin/feedback

GET https://feedback-collection-management-backend.onrender.com