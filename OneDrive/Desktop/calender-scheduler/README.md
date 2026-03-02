# Calendar Scheduler Management System

A comprehensive full-stack calendar scheduling application built with Spring Boot and React. The application provides features for managing events, setting reminders, and supporting recurring events with user authentication.

## Features

- **User Authentication**: Secure login and signup with JWT token-based authentication
- **Event Management**: Create, read, update, and delete calendar events
- **Advanced Filtering**: Filter events by date range, specific dates, months, and status
- **Reminders**: Set multiple reminders for events with different notification types (IN_APP, EMAIL, SMS)
- **Recurring Events**: Support for daily, weekly, biweekly, monthly, and yearly recurring events
- **User Management**: User profiles with timezone support
- **REST API**: Fully documented API with Swagger/OpenAPI
- **Security**: Spring Security with JWT authentication and CORS support

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: MySQL 8.0 (with PostgreSQL support)
- **ORM**: Spring Data JPA with Hibernate
- **Security**: Spring Security with JWT (JJWT 0.12.3)
- **Build Tool**: Maven
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Testing**: JUnit 5, Mockito

### Frontend (Planned)
- React 18+
- Axios for API communication
- React Router for navigation
- Context API for state management

## Project Structure

```
calendar-scheduler/
├── ARCHITECTURE.md                          # Detailed architecture documentation
├── .gitignore                              # Git ignore rules
├── backend/
│   ├── pom.xml                             # Maven dependencies and configuration
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/scheduler/
│   │   │   │   ├── CalendarSchedulerApplication.java  # Main entry point
│   │   │   │   ├── config/                 # Spring configuration classes
│   │   │   │   │   ├── SecurityConfig.java
│   │   │   │   │   ├── CorsConfig.java
│   │   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   │   └── CustomUserDetailsService.java
│   │   │   │   ├── controller/              # REST API controllers
│   │   │   │   │   ├── AuthController.java
│   │   │   │   │   ├── EventController.java
│   │   │   │   │   ├── ReminderController.java
│   │   │   │   │   └── UserController.java
│   │   │   │   ├── entity/                  # JPA entities
│   │   │   │   │   ├── User.java
│   │   │   │   │   ├── Event.java
│   │   │   │   │   └── Reminder.java
│   │   │   │   ├── repository/              # Data access layer
│   │   │   │   │   ├── UserRepository.java
│   │   │   │   │   ├── EventRepository.java
│   │   │   │   │   └── ReminderRepository.java
│   │   │   │   ├── service/                 # Business logic layer
│   │   │   │   │   ├── AuthService.java
│   │   │   │   │   ├── UserService.java
│   │   │   │   │   ├── EventService.java
│   │   │   │   │   └── ReminderService.java
│   │   │   │   ├── dto/                     # Data transfer objects
│   │   │   │   │   ├── UserDTO.java
│   │   │   │   │   ├── EventDTO.java
│   │   │   │   │   ├── ReminderDTO.java
│   │   │   │   │   ├── LoginRequestDTO.java
│   │   │   │   │   ├── SignupRequestDTO.java
│   │   │   │   │   └── AuthResponseDTO.java
│   │   │   │   ├── security/                # Security-related classes
│   │   │   │   │   ├── JwtTokenProvider.java
│   │   │   │   │   └── JwtAuthenticationFilter.java
│   │   │   │   ├── exception/               # Custom exceptions
│   │   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   │   ├── DuplicateResourceException.java
│   │   │   │   │   └── UnauthorizedException.java
│   │   │   │   └── util/                    # Utility classes
│   │   │   └── resources/
│   │   │       └── application.yml          # Application configuration
│   │   └── test/java/com/scheduler/         # Unit tests (to be implemented)
│   └── target/                              # Build output
└── README.md                                # This file
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.8.0 or higher
- MySQL 8.0 or PostgreSQL
- Git

### Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/SujithAkkineni/scriptwriter--450bd.git
   cd calendar-scheduler
   ```

2. **Create MySQL Database**
   ```sql
   CREATE DATABASE calendar_scheduler_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

3. **Configure Environment Variables** (Optional)
   Create a `.env` file in the `backend` directory:
   ```
   JWT_SECRET=your-secret-key-minimum-32-characters-long
   ```

4. **Build the Backend**
   ```bash
   cd backend
   mvn clean install
   ```

5. **Run the Backend**
   ```bash
   mvn spring-boot:run
   ```

   The backend will start on `http://localhost:8080/api`

6. **Access API Documentation**
   - Swagger UI: `http://localhost:8080/api/swagger-ui.html`
   - OpenAPI JSON: `http://localhost:8080/api/v3/api-docs`

## API Endpoints

### Authentication
- `POST /api/auth/signup` - Register a new user
- `POST /api/auth/login` - Login and get JWT token
- `POST /api/auth/refresh` - Refresh JWT token

### Users
- `GET /api/users/me` - Get current user details
- `GET /api/users/{userId}` - Get user by ID

### Events
- `POST /api/events` - Create a new event
- `GET /api/events` - Get all events for current user
- `GET /api/events/{eventId}` - Get event by ID
- `PUT /api/events/{eventId}` - Update event
- `DELETE /api/events/{eventId}` - Delete event
- `GET /api/events/status/{status}` - Get events by status
- `GET /api/events/dateRange?startDate=...&endDate=...` - Get events by date range
- `GET /api/events/date?date=...` - Get events for a specific date
- `GET /api/events/month?year=...&month=...` - Get events for a specific month

### Reminders
- `POST /api/reminders` - Create a new reminder
- `GET /api/reminders/{reminderId}` - Get reminder by ID
- `PUT /api/reminders/{reminderId}` - Update reminder
- `DELETE /api/reminders/{reminderId}` - Delete reminder
- `GET /api/reminders/event/{eventId}` - Get reminders for an event
- `GET /api/reminders/event/{eventId}/pending` - Get pending reminders for an event
- `GET /api/reminders/pending` - Get pending reminders for current user
- `GET /api/reminders/upcoming` - Get upcoming reminders
- `POST /api/reminders/{reminderId}/mark-sent` - Mark reminder as sent
- `POST /api/reminders/{reminderId}/mark-failed` - Mark reminder as failed

## Request & Response Examples

### Sign Up
**Request:**
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "securePassword123",
  "firstName": "John",
  "lastName": "Doe",
  "timezone": "America/New_York"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "user": {
    "id": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "timezone": "America/New_York"
  }
}
```

### Create Event
**Request:**
```json
{
  "title": "Team Meeting",
  "description": "Quarterly planning meeting",
  "startTime": "2024-03-15T10:00:00",
  "endTime": "2024-03-15T11:00:00",
  "location": "Conference Room A",
  "status": "SCHEDULED",
  "recurrencePattern": "WEEKLY",
  "recurrenceEndDate": "2024-06-15T11:00:00",
  "userId": 1
}
```

**Response:**
```json
{
  "id": 1,
  "title": "Team Meeting",
  "description": "Quarterly planning meeting",
  "startTime": "2024-03-15T10:00:00",
  "endTime": "2024-03-15T11:00:00",
  "location": "Conference Room A",
  "status": "SCHEDULED",
  "recurrencePattern": "WEEKLY",
  "recurrenceEndDate": "2024-06-15T11:00:00",
  "userId": 1,
  "createdAt": "2024-03-01T09:00:00",
  "updatedAt": "2024-03-01T09:00:00"
}
```

### Create Reminder
**Request:**
```json
{
  "minutesBefore": 15,
  "type": "IN_APP",
  "eventId": 1
}
```

**Response:**
```json
{
  "id": 1,
  "minutesBefore": 15,
  "type": "IN_APP",
  "status": "PENDING",
  "eventId": 1,
  "createdAt": "2024-03-01T09:00:00",
  "updatedAt": "2024-03-01T09:00:00"
}
```

## Authentication

All protected endpoints require a JWT token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

The JWT token is obtained after successful login or signup and contains:
- Username (subject)
- Issued at time
- Expiration time (24 hours by default)

## Database Schema

The application uses three main tables:

### users
- `id` - Primary key
- `username` - Unique username (required)
- `email` - Unique email (required)
- `password` - Encrypted password
- `first_name` - User's first name
- `last_name` - User's last name
- `timezone` - User's timezone
- `created_at` - Account creation timestamp
- `updated_at` - Last update timestamp

### events
- `id` - Primary key
- `title` - Event title (required)
- `description` - Event description
- `start_time` - Event start time (required)
- `end_time` - Event end time (required)
- `location` - Event location
- `status` - Event status (SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED)
- `recurrence_pattern` - Recurrence pattern (NONE, DAILY, WEEKLY, BIWEEKLY, MONTHLY, YEARLY)
- `recurrence_end_date` - When recurring event ends
- `user_id` - Foreign key to users table
- `created_at` - Event creation timestamp
- `updated_at` - Last update timestamp

### reminders
- `id` - Primary key
- `minutes_before` - Minutes before event to trigger reminder
- `type` - Reminder type (IN_APP, EMAIL, SMS)
- `status` - Reminder status (PENDING, SENT, FAILED, DISMISSED)
- `event_id` - Foreign key to events table
- `created_at` - Reminder creation timestamp
- `updated_at` - Last update timestamp

## Error Handling

The application uses standardized error responses:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid request parameters",
  "timestamp": "2024-03-01T09:00:00"
}
```

Common error codes:
- `400` - Bad Request (validation errors)
- `401` - Unauthorized (authentication failures)
- `404` - Not Found (resource doesn't exist)
- `409` - Conflict (duplicate resource)
- `500` - Internal Server Error

## Security Features

1. **Password Encryption**: User passwords are encrypted using BCrypt with salt
2. **JWT Authentication**: Stateless authentication using JWT tokens
3. **CORS Configuration**: Configured to allow requests from frontend applications
4. **Role-Based Access Control**: User roles managed through Spring Security
5. **SQL Injection Prevention**: Using parameterized queries through JPA
6. **CSRF Protection**: Disabled for API (stateless JWT authentication)

## Testing

Unit tests for services and repositories are located in `src/test/java/com/scheduler/`

To run tests:
```bash
mvn test
```

To run tests with coverage:
```bash
mvn test jacoco:report
```

## Performance Considerations

1. **Database Indexing**: Indexes on frequently queried columns (user_id, start_time)
2. **Connection Pooling**: HikariCP for efficient database connection management
3. **Pagination**: Ready for implementation on list endpoints
4. **Caching**: Can be implemented at service layer for frequently accessed data
5. **Lazy Loading**: Entity relationships configured for optimal database queries

## Future Enhancements

1. **Email & SMS Notifications**: Integration with email and SMS services
2. **Calendar Sharing**: Share calendars with other users
3. **Event Categories**: Organize events by categories
4. **Notifications**: Real-time push notifications
5. **File Attachments**: Attach files to events
6. **Calendar Synchronization**: Sync with Google Calendar, Outlook, etc.
7. **Analytics**: Usage analytics and statistics
8. **Mobile App**: Native mobile application
9. **Advanced Searching**: Full-text search capabilities
10. **Event Conflicts**: Detection and alerts for scheduling conflicts

## Development Guidelines

### Code Style
- Follow Google Java Style Guide
- Use meaningful variable and method names
- Add Javadoc comments for public methods
- Keep methods focused and concise

### Commit Messages
- Use descriptive commit messages
- Format: `[Type] Brief description`
- Types: feat, fix, refactor, test, docs, chore

### Branching Strategy
- `main` - Production-ready code
- `develop` - Development branch
- Feature branches: `feature/feature-name`
- Bug fix branches: `bugfix/issue-name`

## Troubleshooting

### Database Connection Issues
```
Error: Cannot get a connection, pool error Timeout waiting for idle object
```
**Solution**: Ensure MySQL is running and credentials in `application.yml` are correct

### JWT Token Validation Failed
```
Error: Could not set user authentication in security context
```
**Solution**: Ensure the Authorization header includes "Bearer " prefix

### Port Already in Use
```
Error: Port 8080 is already in use
```
**Solution**: Change the port in `application.yml` or stop the process using port 8080

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m '[feat] Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For issues and questions:
1. Check existing GitHub issues
2. Create a new issue with detailed description
3. Contact the development team

## Authors

- Sujith Akkineni - Project Lead

## Changelog

### Version 1.0.0 (Current)
- Initial project setup with Spring Boot backend
- User authentication with JWT
- Event management system
- Reminder system
- Database schema design and implementation
- REST API with Swagger documentation
- Spring Security configuration
- Global exception handling
- Comprehensive logging

## Next Steps

1. **Create React Frontend** - Build the frontend UI components
2. **Write Unit Tests** - Add comprehensive test coverage
3. **Add Integration Tests** - Test API endpoints
4. **Deploy to Production** - Setup CI/CD pipeline
5. **Monitor & Log** - Setup application monitoring and log aggregation

---

**Last Updated**: March 2024
**Version**: 1.0.0
