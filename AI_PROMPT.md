# AI Agent Prompt: Design Tracker Application

## Project Overview
Build a comprehensive web-based design project management and tracking system (Design Tracker) that helps creative teams and design agencies manage their design projects, track progress, manage assets, handle client feedback, and monitor deadlines.

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.x (Java 17+)
- **Database**: PostgreSQL (with Flyway for migrations)
- **Security**: Spring Security with JWT authentication
- **File Storage**: Local file system or AWS S3 (configurable)
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito

### Frontend
- **Framework**: React.js 18+ with TypeScript
- **State Management**: React Context API + React Query (TanStack Query)
- **UI Library**: Material-UI (MUI) or Ant Design
- **Routing**: React Router v6
- **HTTP Client**: Axios
- **Form Handling**: React Hook Form
- **Build Tool**: Vite
- **Styling**: CSS Modules or Styled Components

## Core Features to Implement

### 1. Authentication & Authorization
- User registration and login
- JWT-based authentication
- Role-based access control (Admin, Project Manager, Designer, Client)
- Password reset functionality
- User profile management

### 2. Project Management
- Create, edit, delete projects
- Project categories/tags
- Project status tracking (Draft, In Progress, Review, Approved, Completed, On Hold)
- Project priority levels (Low, Medium, High, Urgent)
- Project timeline and deadlines
- Project description and notes
- Client assignment to projects
- Team member assignment
- Project search and filtering

### 3. Task Management
- Create tasks within projects
- Task assignment to team members
- Task status (To Do, In Progress, Review, Done, Blocked)
- Task priority
- Task due dates
- Task dependencies
- Task comments and updates
- Subtasks support

### 4. Design Asset Management
- Upload design files (images, PDFs, videos, etc.)
- File versioning system
- Asset organization by project
- Asset preview functionality
- File type filtering
- File size limits and validation
- Asset metadata (dimensions, file size, upload date, uploader)
- Asset download functionality
- Bulk upload support

### 5. Client Feedback System
- Client feedback/comment threads on projects and assets
- Feedback status (New, In Review, Addressed, Resolved)
- @mention functionality for team members
- Email notifications for feedback
- Feedback history tracking
- Mark feedback as resolved

### 6. Time Tracking
- Log time spent on projects/tasks
- Time entry with description
- Time reports and analytics
- Export time logs
- Time approval workflow (for managers)

### 7. Dashboard & Analytics
- Overview dashboard with key metrics
- Project status overview
- Task completion statistics
- Time tracking analytics
- Upcoming deadlines
- Recent activity feed
- Project progress visualization
- Team workload distribution

### 8. Notifications
- Real-time notifications (WebSocket or Server-Sent Events)
- Email notifications for:
  - Project assignments
  - Task assignments
  - New feedback
  - Deadline reminders
  - Status changes
- Notification preferences/settings

### 9. Reports & Export
- Project reports
- Time tracking reports
- Team performance reports
- Export to PDF/Excel
- Custom date range filtering

### 10. Settings & Configuration
- User profile settings
- Notification preferences
- Company/organization settings (for admins)
- File upload limits configuration
- Theme preferences (light/dark mode)

## Technical Requirements

### Backend Requirements
1. **RESTful API Design**
   - Follow REST conventions
   - Proper HTTP status codes
   - Consistent response format
   - API versioning (v1)

2. **Database Design**
   - Normalized database schema
   - Proper indexing for performance
   - Soft deletes where appropriate
   - Audit fields (created_at, updated_at, created_by, updated_by)

3. **Security**
   - Password encryption (BCrypt)
   - JWT token expiration and refresh mechanism
   - CORS configuration
   - Input validation and sanitization
   - SQL injection prevention
   - File upload security (type validation, size limits)

4. **Error Handling**
   - Global exception handler
   - Custom exception classes
   - Meaningful error messages
   - Proper logging

5. **Code Quality**
   - Follow SOLID principles
   - Service layer pattern
   - Repository pattern
   - DTO pattern for API responses
   - Proper code documentation

### Frontend Requirements
1. **Component Architecture**
   - Reusable components
   - Proper component structure
   - Custom hooks for common logic
   - Error boundaries

2. **State Management**
   - Context API for global state (auth, theme)
   - React Query for server state
   - Local state for component-specific data

3. **Routing**
   - Protected routes
   - Role-based route access
   - Route guards

4. **UI/UX**
   - Responsive design (mobile, tablet, desktop)
   - Loading states
   - Error states
   - Empty states
   - Accessibility considerations (ARIA labels, keyboard navigation)

5. **Performance**
   - Code splitting
   - Lazy loading
   - Image optimization
   - Debouncing for search inputs

## API Endpoints Structure

### Authentication
- POST /api/v1/auth/register
- POST /api/v1/auth/login
- POST /api/v1/auth/refresh
- POST /api/v1/auth/logout
- POST /api/v1/auth/forgot-password
- POST /api/v1/auth/reset-password

### Projects
- GET /api/v1/projects
- POST /api/v1/projects
- GET /api/v1/projects/{id}
- PUT /api/v1/projects/{id}
- DELETE /api/v1/projects/{id}
- GET /api/v1/projects/{id}/tasks
- GET /api/v1/projects/{id}/assets
- GET /api/v1/projects/{id}/time-entries

### Tasks
- GET /api/v1/tasks
- POST /api/v1/tasks
- GET /api/v1/tasks/{id}
- PUT /api/v1/tasks/{id}
- DELETE /api/v1/tasks/{id}
- PUT /api/v1/tasks/{id}/status
- POST /api/v1/tasks/{id}/comments

### Assets
- GET /api/v1/assets
- POST /api/v1/assets
- GET /api/v1/assets/{id}
- DELETE /api/v1/assets/{id}
- GET /api/v1/assets/{id}/download
- POST /api/v1/assets/{id}/versions

### Feedback
- GET /api/v1/feedback
- POST /api/v1/feedback
- GET /api/v1/feedback/{id}
- PUT /api/v1/feedback/{id}
- PUT /api/v1/feedback/{id}/resolve

### Time Tracking
- GET /api/v1/time-entries
- POST /api/v1/time-entries
- PUT /api/v1/time-entries/{id}
- DELETE /api/v1/time-entries/{id}

### Dashboard
- GET /api/v1/dashboard/stats
- GET /api/v1/dashboard/recent-activities
- GET /api/v1/dashboard/upcoming-deadlines

### Users
- GET /api/v1/users
- GET /api/v1/users/{id}
- PUT /api/v1/users/{id}
- PUT /api/v1/users/{id}/password

## Database Schema Overview

### Core Tables
- users (id, email, password, name, role, avatar_url, created_at, updated_at)
- projects (id, name, description, status, priority, client_id, manager_id, deadline, created_at, updated_at)
- tasks (id, project_id, title, description, status, priority, assignee_id, due_date, created_at, updated_at)
- assets (id, project_id, name, file_path, file_type, file_size, version, uploaded_by, created_at, updated_at)
- feedback (id, project_id, asset_id, user_id, content, status, created_at, updated_at)
- time_entries (id, project_id, task_id, user_id, hours, description, date, created_at, updated_at)
- notifications (id, user_id, type, title, message, read, created_at)

## Implementation Guidelines

1. **Start with Backend**
   - Set up Spring Boot project structure
   - Configure database connection
   - Implement authentication first
   - Then implement core features one by one
   - Write unit tests for services
   - Write integration tests for controllers

2. **Then Frontend**
   - Set up React project with Vite
   - Implement authentication pages
   - Create layout components
   - Implement feature pages
   - Connect to backend APIs
   - Add error handling and loading states

3. **Integration**
   - Test API endpoints with Postman/Swagger
   - Test frontend-backend integration
   - Handle CORS properly
   - Test file uploads
   - Test real-time features

4. **Documentation**
   - API documentation (Swagger)
   - README with setup instructions
   - Code comments where necessary

## Additional Considerations

- Support for multiple languages (i18n) - optional
- Dark mode support
- File preview for common formats
- Drag and drop file upload
- Rich text editor for descriptions/comments
- Calendar view for deadlines
- Gantt chart for project timeline - optional
- Integration with design tools (Figma, Adobe) - optional future enhancement

## Testing Requirements

- Backend: Unit tests (80%+ coverage), Integration tests
- Frontend: Component tests, Integration tests
- E2E testing (optional but recommended)

## Deployment Considerations

- Environment variables for configuration
- Docker support (optional)
- CI/CD pipeline setup (optional)
- Database migration scripts
- File storage configuration (local or cloud)

