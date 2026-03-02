# Calendar Scheduler Management System - Architecture Document

## 1. System Architecture Overview

### Three-Tier Architecture
```
┌─────────────────────────────────────┐
│   Presentation Layer (React)        │
│   - UI Components                   │
│   - State Management (Redux/Context)│
│   - API Client (Axios/Fetch)        │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Application Layer (Spring Boot)   │
│   - REST Controllers                │
│   - Service Layer (Business Logic)  │
│   - Security (JWT Authentication)   │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│   Data Layer (JPA/Hibernate)        │
│   - Repository Pattern              │
│   - Database (MySQL/PostgreSQL)     │
│   - Schema Management               │
└─────────────────────────────────────┘
```

## 2. Backend Architecture (Spring Boot)

### Project Structure
```
calendar-scheduler-backend/
├── src/main/java/com/scheduler
│   ├── CalendarSchedulerApplication.java
│   ├── config/
│   │   ├── SecurityConfig.java
│   │   ├── JwtConfig.java
│   │   └── CorsConfig.java
│   ├── entity/
│   │   ├── User.java
│   │   ├── Event.java
│   │   └── Reminder.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── EventRepository.java
│   │   └── ReminderRepository.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── AuthService.java
│   │   ├── EventService.java
│   │   └── ReminderService.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── EventController.java
│   │   └── UserController.java
│   ├── dto/
│   │   ├── LoginRequest.java
│   │   ├── LoginResponse.java
│   │   ├── EventDTO.java
│   │   └── UserDTO.java
│   ├── security/
│   │   ├── JwtTokenProvider.java
│   │   ├── JwtAuthenticationFilter.java
│   │   └── CustomUserDetailsService.java
│   ├── exception/
│   │   ├── ResourceNotFoundException.java
│   │   └── GlobalExceptionHandler.java
│   └── util/
│       └── DateUtil.java
├── src/main/resources/
│   ├── application.yml
│   ├── application-dev.yml
│   └── application-prod.yml
├── pom.xml
└── .env.example
```

### Key Design Patterns Used
1. **Repository Pattern** - Data access abstraction
2. **Service Layer Pattern** - Business logic encapsulation
3. **DTO Pattern** - Data transfer between layers
4. **Strategy Pattern** - Security configurations
5. **Factory Pattern** - Entity creation
6. **Decorator Pattern** - JWT token wrapping

## 3. Frontend Architecture (React)

### Project Structure
```
calendar-scheduler-frontend/
├── public/
│   ├── index.html
│   └── favicon.ico
├── src/
│   ├── index.js
│   ├── App.js
│   ├── App.css
│   ├── components/
│   │   ├── Auth/
│   │   │   ├── Login.js
│   │   │   ├── Register.js
│   │   │   └── PrivateRoute.js
│   │   ├── Calendar/
│   │   │   ├── Calendar.js
│   │   │   ├── MonthView.js
│   │   │   ├── WeekView.js
│   │   │   └── DayView.js
│   │   ├── Event/
│   │   │   ├── EventForm.js
│   │   │   ├── EventList.js
│   │   │   ├── EventDetail.js
│   │   │   └── EventCard.js
│   │   ├── Navigation/
│   │   │   ├── Header.js
│   │   │   ├── Sidebar.js
│   │   │   └── Navigation.css
│   │   └── Common/
│   │       ├── Modal.js
│   │       ├── Loader.js
│   │       └── Alert.js
│   ├── services/
│   │   ├── api.js
│   │   ├── authService.js
│   │   └── eventService.js
│   ├── context/
│   │   ├── AuthContext.js
│   │   └── EventContext.js
│   ├── hooks/
│   │   ├── useAuth.js
│   │   ├── useEvent.js
│   │   └── useApi.js
│   ├── utils/
│   │   ├── dateUtils.js
│   │   ├── validation.js
│   │   └── constants.js
│   ├── styles/
│   │   ├── variables.css
│   │   ├── global.css
│   │   └── responsive.css
│   └── config/
│       └── apiConfig.js
├── package.json
└── .env.example
```

### State Management
- **React Context API** for:
  - User authentication state
  - Event data
  - UI state (modals, loading, etc.)

### API Communication
- **Axios** for HTTP requests
- **API service layer** for clean abstraction
- **Interceptors** for JWT token handling

## 4. Database Schema

### Tables Design

#### Users Table
```sql
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) UNIQUE NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  full_name VARCHAR(100),
  phone VARCHAR(20),
  timezone VARCHAR(50) DEFAULT 'UTC',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  is_active BOOLEAN DEFAULT TRUE,
  UNIQUE KEY unique_email (email),
  UNIQUE KEY unique_username (username)
);
```

#### Events Table
```sql
CREATE TABLE events (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT NOT NULL,
  title VARCHAR(255) NOT NULL,
  description TEXT,
  start_time DATETIME NOT NULL,
  end_time DATETIME NOT NULL,
  location VARCHAR(255),
  event_type VARCHAR(50) DEFAULT 'MEETING',
  color VARCHAR(7) DEFAULT '#3498db',
  is_all_day BOOLEAN DEFAULT FALSE,
  is_recurring BOOLEAN DEFAULT FALSE,
  recurrence_pattern VARCHAR(50),
  reminder_minutes INT DEFAULT 15,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  created_by BIGINT,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  FOREIGN KEY (created_by) REFERENCES users(id),
  INDEX idx_user_id (user_id),
  INDEX idx_start_time (start_time),
  INDEX idx_end_time (end_time)
);
```

#### Reminders Table
```sql
CREATE TABLE reminders (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  event_id BIGINT NOT NULL,
  user_id BIGINT NOT NULL,
  reminder_time DATETIME NOT NULL,
  reminder_type VARCHAR(50) DEFAULT 'IN_APP',
  status VARCHAR(50) DEFAULT 'PENDING',
  sent_at DATETIME,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  INDEX idx_reminder_time (reminder_time),
  INDEX idx_status (status)
);
```

## 5. API Endpoints Design

### Authentication Endpoints
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `POST /api/auth/logout` - User logout
- `POST /api/auth/refresh` - Refresh JWT token
- `GET /api/auth/me` - Get current user

### Event Endpoints
- `GET /api/events` - List all events (with pagination/filtering)
- `GET /api/events/{id}` - Get event details
- `POST /api/events` - Create new event
- `PUT /api/events/{id}` - Update event
- `DELETE /api/events/{id}` - Delete event
- `GET /api/events/date/{date}` - Get events by date
- `GET /api/events/month/{year}/{month}` - Get month events

### Reminder Endpoints
- `GET /api/reminders` - List reminders
- `POST /api/reminders/{eventId}` - Create reminder
- `PUT /api/reminders/{id}` - Update reminder
- `DELETE /api/reminders/{id}` - Delete reminder

### User Endpoints
- `GET /api/users/{id}` - Get user profile
- `PUT /api/users/{id}` - Update user profile
- `DELETE /api/users/{id}` - Delete account

## 6. Security Strategy

### Authentication
- **JWT (JSON Web Tokens)** for stateless authentication
- **Spring Security** integration
- **Refresh token** rotation strategy

### Authorization
- **Role-based access control** (future enhancement)
- **Method-level security** with @PreAuthorize

### Data Protection
- **Password hashing** with BCrypt
- **HTTPS/TLS** for production
- **CORS** configuration for frontend domain
- **Input validation** and sanitization

## 7. Error Handling Strategy

### Exception Hierarchy
```
RuntimeException
├── ResourceNotFoundException (404)
├── UnauthorizedException (401)
├── ForbiddenException (403)
├── BadRequestException (400)
└── InternalServerException (500)
```

### Global Exception Handler
- Centralized error handling
- Consistent error response format
- Logging of all exceptions

## 8. Technology Stack Summary

### Backend
- **Java 17+**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **Spring Security**
- **MySQL 8.0 / PostgreSQL 14+**
- **Maven**
- **Lombok** for reducing boilerplate
- **Springdoc OpenAPI** for API documentation
- **JUnit 5** and **Mockito** for testing

### Frontend
- **React 18+**
- **React Router** for navigation
- **Axios** for HTTP
- **React Context API** for state
- **CSS Modules** for styling
- **Jest** and **React Testing Library** for testing

### DevOps & Tools
- **Docker** for containerization
- **Git** for version control
- **Postman/Swagger** for API testing
- **VS Code / IntelliJ IDEA** for development

## 9. Development Workflow

1. **Setup Phase** - Initialize projects, configure dependencies
2. **Core Development** - Implement entities, repositories, services
3. **API Development** - Create REST endpoints
4. **Frontend Development** - Build React components
5. **Integration** - Connect frontend and backend
6. **Testing** - Unit and integration tests
7. **Documentation** - API docs, user guide
8. **Deployment** - Docker, production setup

## 10. Performance Considerations

- **Database indexing** on frequently queried columns
- **Pagination** for event listing
- **Caching** strategy for user data
- **Lazy loading** of event details
- **Connection pooling** for database
- **Gzip compression** for API responses

## 11. Future Enhancements

1. **Real-time notifications** (WebSocket)
2. **Team collaboration** (shared calendars)
3. **AI recommendations** (smart scheduling)
4. **Mobile apps** (iOS/Android)
5. **Cloud sync** (AWS/Azure)
6. **Advanced analytics** (usage statistics)
7. **Integration** with Google Calendar, Outlook
8. **Multi-language** support
9. **Two-factor authentication** (2FA)
10. **Audit logging** for compliance

---

**Author:** Senior Full-Stack Developer
**Created:** 2026-03-02
**Version:** 1.0
