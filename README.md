# Smart Job Application Tracker

<p align="center">
  <strong>A Full-Stack Job Search Management Platform</strong>
</p>

<p align="center">
  Track applications, manage interviews, monitor your progress, and identify skill gaps — all in one place.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-Backend-6DB33F?logo=springboot" />
  <img src="https://img.shields.io/badge/React-Frontend-61DAFB?logo=react" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql" />
  <img src="https://img.shields.io/badge/Security-JWT-black?logo=jsonwebtokens" />
  <img src="https://img.shields.io/badge/Docker-Containerized-2496ED?logo=docker" />
</p>

---

## Overview

**Smart Job Application Tracker** is a full-stack web application designed to simplify and organize the job search process.

Managing multiple job applications across different companies can become difficult. Keeping track of application statuses, interview schedules, job descriptions, and required skills often leads to scattered information and missed opportunities.

This platform provides a centralized workspace where users can manage their entire job search journey.

Users can securely register and log in, create and manage job applications, schedule interviews, search and filter applications, and compare their existing technical skills against job descriptions using a keyword-based skill matching engine.

The application follows a secure backend architecture with user-specific data isolation, JWT-based authentication, and persistent MySQL storage.

## Application Preview

<p align="center">
  <img src="https://github.com/user-attachments/assets/d2daae1b-9629-42df-a122-a84fa1cd63d7" width="100%" alt="Smart Job Application Tracker Dashboard"/>
  <br/>
  <em>Application Dashboard</em>
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/81346a8f-9067-49f0-b5f7-60fb6020a26c" width="100%" alt="Smart Job Application Tracker Interface"/>
  <br/>
  <em>Application Management Interface</em>
</p>

## Key Features

### 1. Secure Authentication
- User registration and login.
- JWT-based authentication and authorization.
- BCrypt password hashing.
- Protected API endpoints.
- User-specific application data isolation.

### 2. Job Application Management
- Add new job applications.
- View all saved applications.
- Update application details.
- Delete applications.
- Track application status throughout the hiring process.

### 3. Search, Filter & Sorting
- Search applications by relevant information.
- Filter applications based on status.
- Sort applications by:
  - Company name
  - Job position
  - Application date
  - Application status
- Paginated application results.

### 4. Interview Tracking
- Organize interview-related information with job applications.
- Maintain visibility into the interview process.
- Manage your application journey more efficiently.

### 5. Skill Gap Analysis
- Compare your technical skills with job requirements.
- Submit a job description and your existing skills.
- Identify matching skills and missing keywords.
- Get a basic overview of the skills you may need to improve.

**Note:** The skill matching feature uses keyword-based comparison. It is intended as a learning and preparation assistant, not an automated recruitment or hiring assessment.

### 6. Database Persistence
- MySQL relational database.
- Persistent storage using Docker volumes.
- User-specific application records.
- Structured backend data management.

### 7. Docker Support
- Dockerized frontend and backend services.
- Docker Compose orchestration.
- Simplified application setup.
- Persistent MySQL data through Docker volumes.

## Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | React.js, JavaScript, HTML, CSS |
| Backend | Java 17, Spring Boot |
| Security | Spring Security, JWT, BCrypt |
| Database | MySQL |
| Data Access | Spring Data JPA, Hibernate |
| API | RESTful APIs |
| Build Tool | Maven, npm |
| Containerization | Docker, Docker Compose |
| Development Tools | VS Code, IntelliJ IDEA, Postman, Git, GitHub |

## System Architecture

The application follows a client-server architecture.

```text
              USER
                |
                v
        REACT FRONTEND
          localhost:5173
                |
                | HTTP Requests
                | JWT Bearer Token
                v
        SPRING BOOT BACKEND
          localhost:8080
                |
        +-------+-------+
        |               |
        v               v
  SPRING SECURITY    REST CONTROLLERS
        |               |
        v               v
   JWT VALIDATION   BUSINESS LOGIC
                        |
                        v
                  SPRING DATA JPA
                        |
                        v
                   MYSQL DATABASE
                     Port 3306
```

### Request Flow

1. The user interacts with the React frontend.
2. The frontend sends HTTP requests to the Spring Boot backend.
3. Spring Security validates authentication using JWT.
4. Backend controllers process the incoming requests.
5. Business logic handles the requested operations.
6. Spring Data JPA communicates with MySQL.
7. The backend returns the response to the frontend.

## Project Structure

```text
Smart-Job-Application-Tracker/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── .../
│   │   │   │       ├── config/
│   │   │   │       ├── controller/
│   │   │   │       ├── dto/
│   │   │   │       ├── entity/
│   │   │   │       ├── repository/
│   │   │   │       ├── security/
│   │   │   │       └── service/
│   │   │   │
│   │   │   └── resources/
│   │   │
│   │   └── test/
│   └── pom.xml
│
├── frontend/
│   ├── public/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── ...
│   └── package.json
│
├── docker-compose.yml
├── .env.example
├── .gitignore
└── README.md
```

*Note: The structure above illustrates the intended organization. Adjust folder
