# Design Tracker

A comprehensive web-based design project management and tracking system that helps creative teams and design agencies manage their design projects, track progress, manage assets, handle client feedback, and monitor deadlines.

## Features

- **Project Management**: Create, manage, and track design projects with status, priority, and deadlines
- **Task Management**: Organize tasks within projects with assignments, status tracking, and dependencies
- **Asset Management**: Upload, version, and organize design files with preview capabilities
- **Client Feedback**: Collect and manage client feedback on projects and assets with comment threads
- **Time Tracking**: Log and track time spent on projects and tasks with reporting
- **Dashboard & Analytics**: View project statistics, progress, and team performance
- **Notifications**: Real-time notifications for assignments, feedback, and deadlines
- **Reports**: Generate project and time tracking reports with export capabilities
- **Role-Based Access**: Support for Admin, Project Manager, Designer, and Client roles

## Technology Stack

### Backend
- Spring Boot 3.x (Java 17+)
- PostgreSQL
- Spring Security with JWT
- Flyway for database migrations
- Maven

### Frontend
- React.js 18+ with TypeScript
- Material-UI (MUI)
- React Router v6
- Axios
- React Query
- Vite

## Project Structure

```
design-tracker/
├── backend/          # Spring Boot backend
└── frontend/         # React.js frontend
```

## Getting Started

### Prerequisites
- Java 17 or higher
- Node.js 18 or higher
- PostgreSQL 15 or higher
- Maven 3.9 or higher

### Backend Setup

1. Navigate to the backend directory:
```bash
cd backend
```

2. Configure database in `src/main/resources/application.yml`

3. Run the application:
```bash
mvn spring-boot:run
```

The backend will run on `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

The frontend will run on `http://localhost:5173`

## API Documentation

Once the backend is running, access Swagger UI at:
`http://localhost:8080/swagger-ui.html`

## Default Credentials

After initial setup, you can register a new user or use the default admin account (if configured).

## License

MIT

