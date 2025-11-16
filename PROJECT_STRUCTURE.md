# Design Tracker - Project Structure

## Project Name
**design-tracker**

## Short Description
A comprehensive web-based design project management and tracking system that helps creative teams and design agencies manage their design projects, track progress, manage assets, handle client feedback, and monitor deadlines. Built with Spring Boot backend and React.js frontend.

## Project Structure

```
design-tracker/
├── backend/                          # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── designtracker/
│   │   │   │           ├── DesignTrackerApplication.java
│   │   │   │           ├── config/          # Configuration classes
│   │   │   │           │   ├── SecurityConfig.java
│   │   │   │           │   ├── CorsConfig.java
│   │   │   │           │   ├── JwtConfig.java
│   │   │   │           │   ├── WebSocketConfig.java
│   │   │   │           │   └── FileStorageConfig.java
│   │   │   │           ├── controller/      # REST Controllers
│   │   │   │           │   ├── AuthController.java
│   │   │   │           │   ├── UserController.java
│   │   │   │           │   ├── ProjectController.java
│   │   │   │           │   ├── TaskController.java
│   │   │   │           │   ├── AssetController.java
│   │   │   │           │   ├── FeedbackController.java
│   │   │   │           │   ├── TimeEntryController.java
│   │   │   │           │   ├── DashboardController.java
│   │   │   │           │   ├── NotificationController.java
│   │   │   │           │   └── ReportController.java
│   │   │   │           ├── service/         # Business Logic
│   │   │   │           │   ├── AuthService.java
│   │   │   │           │   ├── UserService.java
│   │   │   │           │   ├── ProjectService.java
│   │   │   │           │   ├── TaskService.java
│   │   │   │           │   ├── AssetService.java
│   │   │   │           │   ├── FeedbackService.java
│   │   │   │           │   ├── TimeEntryService.java
│   │   │   │           │   ├── DashboardService.java
│   │   │   │           │   ├── NotificationService.java
│   │   │   │           │   └── FileStorageService.java
│   │   │   │           ├── repository/      # Data Access Layer
│   │   │   │           │   ├── UserRepository.java
│   │   │   │           │   ├── ProjectRepository.java
│   │   │   │           │   ├── TaskRepository.java
│   │   │   │           │   ├── AssetRepository.java
│   │   │   │           │   ├── FeedbackRepository.java
│   │   │   │           │   ├── TimeEntryRepository.java
│   │   │   │           │   └── NotificationRepository.java
│   │   │   │           ├── model/            # Entity Models
│   │   │   │           │   ├── User.java
│   │   │   │           │   ├── Project.java
│   │   │   │           │   ├── Task.java
│   │   │   │           │   ├── Asset.java
│   │   │   │           │   ├── Feedback.java
│   │   │   │           │   ├── TimeEntry.java
│   │   │   │           │   └── Notification.java
│   │   │   │           ├── dto/              # Data Transfer Objects
│   │   │   │           │   ├── request/
│   │   │   │           │   │   ├── LoginRequest.java
│   │   │   │           │   │   ├── RegisterRequest.java
│   │   │   │           │   │   ├── ProjectRequest.java
│   │   │   │           │   │   ├── TaskRequest.java
│   │   │   │           │   │   └── ...
│   │   │   │           │   └── response/
│   │   │   │           │       ├── AuthResponse.java
│   │   │   │           │       ├── ProjectResponse.java
│   │   │   │           │       ├── TaskResponse.java
│   │   │   │           │       └── ...
│   │   │   │           ├── security/        # Security & Authentication
│   │   │   │           │   ├── JwtTokenProvider.java
│   │   │   │           │   ├── JwtAuthenticationFilter.java
│   │   │   │           │   ├── UserDetailsServiceImpl.java
│   │   │   │           │   └── SecurityUser.java
│   │   │   │           ├── exception/       # Exception Handling
│   │   │   │           │   ├── GlobalExceptionHandler.java
│   │   │   │           │   ├── ResourceNotFoundException.java
│   │   │   │           │   ├── BadRequestException.java
│   │   │   │           │   └── UnauthorizedException.java
│   │   │   │           └── util/            # Utilities
│   │   │   │               ├── DateUtil.java
│   │   │   │               └── FileUtil.java
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       ├── application-dev.yml
│   │   │       ├── application-prod.yml
│   │   │       └── db/
│   │   │           └── migration/           # Flyway migrations
│   │   │               ├── V1__Initial_schema.sql
│   │   │               └── ...
│   │   └── test/
│   │       └── java/
│   │           └── com/
│   │               └── designtracker/
│   │                   ├── controller/
│   │                   ├── service/
│   │                   └── repository/
│   ├── pom.xml
│   └── README.md
├── frontend/                          # React.js Frontend
│   ├── public/
│   │   ├── index.html
│   │   └── favicon.ico
│   ├── src/
│   │   ├── api/                      # API clients
│   │   │   ├── axios.ts
│   │   │   ├── authApi.ts
│   │   │   ├── projectApi.ts
│   │   │   ├── taskApi.ts
│   │   │   ├── assetApi.ts
│   │   │   ├── feedbackApi.ts
│   │   │   ├── timeEntryApi.ts
│   │   │   └── dashboardApi.ts
│   │   ├── components/               # Reusable components
│   │   │   ├── common/
│   │   │   │   ├── Button/
│   │   │   │   ├── Input/
│   │   │   │   ├── Modal/
│   │   │   │   ├── Loading/
│   │   │   │   ├── ErrorBoundary/
│   │   │   │   └── ...
│   │   │   ├── layout/
│   │   │   │   ├── Header/
│   │   │   │   ├── Sidebar/
│   │   │   │   ├── Footer/
│   │   │   │   └── Layout/
│   │   │   └── features/
│   │   │       ├── ProjectCard/
│   │   │       ├── TaskCard/
│   │   │       ├── AssetUpload/
│   │   │       ├── FeedbackForm/
│   │   │       └── ...
│   │   ├── pages/                    # Page components
│   │   │   ├── auth/
│   │   │   │   ├── Login.tsx
│   │   │   │   ├── Register.tsx
│   │   │   │   └── ForgotPassword.tsx
│   │   │   ├── dashboard/
│   │   │   │   └── Dashboard.tsx
│   │   │   ├── projects/
│   │   │   │   ├── ProjectList.tsx
│   │   │   │   ├── ProjectDetail.tsx
│   │   │   │   └── ProjectForm.tsx
│   │   │   ├── tasks/
│   │   │   │   ├── TaskList.tsx
│   │   │   │   ├── TaskDetail.tsx
│   │   │   │   └── TaskForm.tsx
│   │   │   ├── assets/
│   │   │   │   ├── AssetList.tsx
│   │   │   │   └── AssetDetail.tsx
│   │   │   ├── feedback/
│   │   │   │   └── FeedbackList.tsx
│   │   │   ├── time-tracking/
│   │   │   │   └── TimeEntryList.tsx
│   │   │   ├── reports/
│   │   │   │   └── Reports.tsx
│   │   │   └── settings/
│   │   │       └── Settings.tsx
│   │   ├── context/                  # React Context
│   │   │   ├── AuthContext.tsx
│   │   │   ├── ThemeContext.tsx
│   │   │   └── NotificationContext.tsx
│   │   ├── hooks/                    # Custom hooks
│   │   │   ├── useAuth.ts
│   │   │   ├── useProjects.ts
│   │   │   ├── useTasks.ts
│   │   │   └── ...
│   │   ├── routes/                   # Routing
│   │   │   ├── AppRoutes.tsx
│   │   │   └── ProtectedRoute.tsx
│   │   ├── utils/                    # Utilities
│   │   │   ├── constants.ts
│   │   │   ├── helpers.ts
│   │   │   ├── formatters.ts
│   │   │   └── validators.ts
│   │   ├── types/                    # TypeScript types
│   │   │   ├── user.ts
│   │   │   ├── project.ts
│   │   │   ├── task.ts
│   │   │   ├── asset.ts
│   │   │   └── ...
│   │   ├── styles/                   # Global styles
│   │   │   ├── theme.ts
│   │   │   ├── globals.css
│   │   │   └── variables.css
│   │   ├── App.tsx
│   │   └── main.tsx
│   ├── package.json
│   ├── tsconfig.json
│   ├── vite.config.ts
│   └── README.md
├── .gitignore
├── README.md
└── docker-compose.yml (optional)
```

## Technology Versions

### Backend
- Java: 17+
- Spring Boot: 3.2.x
- PostgreSQL: 15+
- Maven: 3.9+

### Frontend
- Node.js: 18+
- React: 18.2+
- TypeScript: 5.0+
- Vite: 5.0+
- Material-UI: 5.14+

