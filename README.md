# Event Management & Registration Platform

A full-stack web application that allows organizations to create and manage events, publish public event pages, configure ticket categories, build dynamic registration forms, and manage participants.

## Technology Stack

### Backend
- Java 21
- Spring Boot 4.1.3
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- MySQL
- Maven

### Frontend
- React
- Vite
- React Router
- Axios
- Bootstrap

## Features Implemented

### 1. Organization Authentication
- Organization signup and login.
- Password encryption using BCrypt.
- JWT-based authentication.
- Organization profile retrieval.
- Organization-specific access to events and registrations.

### 2. Event Management
- Create, view, update and delete events.
- Publish and unpublish events.
- Automatically generated event slugs.
- Organization ownership validation.

### 3. Ticket Category Management
- Create multiple ticket categories.
- Configure ticket prices and quantities.
- Set registration opening and closing dates.
- Track available ticket quantities.

### 4. Landing Page Builder
- Configure event heading and description.
- Add event highlights and banner image URL.
- Customize primary and secondary colors.
- Select font family.
- Public landing page access.

### 5. Dynamic Registration Form
- Add custom registration fields.
- Support text and dropdown fields.
- Configure required and optional fields.
- Configure dropdown options and display order.
- Store submitted custom field responses.

### 6. Public Event Registration
- Public event pages accessible without login.
- Display event details and ticket categories.
- Dynamic registration form fields.
- Submit attendee information.
- Generate unique registration numbers.
- Automatically decrease available ticket quantity.

### 7. Participant Management
- View event registrations.
- Search participants by name, email or registration number in the frontend.
- Export participant information as CSV.

## Project Structure

```text
EventPlatform/
│
├── backend/
│   └── event-platform/
│       ├── src/main/java/
│       │   └── com/addon/eventplatform/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── dto/
│       │       ├── entity/
│       │       ├── enums/
│       │       ├── exception/
│       │       ├── mapper/
│       │       ├── repository/
│       │       ├── security/
│       │       └── service/
│       └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── pages/
│   │   ├── App.jsx
│   │   └── main.jsx
│   └── package.json
│
└── README.md
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE event_platform_db;
```

Configure your local backend `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/event_platform_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Configure your JWT secret and expiration locally as well. Never commit real database passwords or JWT secrets.

Hibernate automatically creates and updates the database tables based on the JPA entities.

## Running the Application

### Backend

Navigate to:

```bash
cd backend/event-platform
```

Run:

```bash
.\mvnw.cmd spring-boot:run
```

Backend URL:

`http://localhost:8080`

### Frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

Frontend URL:

`http://localhost:5173`

## Important API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/signup` | Organization signup |
| POST | `/api/auth/login` | Organization login |
| GET | `/api/organizations/me` | Organization profile |
| POST | `/api/events` | Create event |
| GET | `/api/events` | Get organization's events |
| PUT | `/api/events/{id}` | Update event |
| DELETE | `/api/events/{id}` | Delete event |
| PATCH | `/api/events/{id}/publish` | Publish event |
| PATCH | `/api/events/{id}/unpublish` | Unpublish event |
| POST | `/api/events/{id}/tickets` | Create ticket category |
| PUT | `/api/events/{id}/landing-page` | Save landing page |
| POST | `/api/events/{id}/registration-form/fields` | Add custom form field |
| GET | `/api/events/{id}/registrations` | View participants |
| GET | `/api/events/public/{slug}` | View public event |
| GET | `/api/public/events/{slug}/tickets` | View public tickets |
| POST | `/api/public/events/{slug}/tickets/{ticketCategoryId}/registrations` | Register for event |

## Security

- Passwords are stored as BCrypt hashes.
- JWT tokens are used for authenticated requests.
- Public event and registration endpoints do not require organization login.
- Organization ownership is checked on protected event and registration operations.
- CORS is configured for the local React development origin.

## Build Verification

The following commands were successfully executed during development:

**Frontend**

```bash
npm run build
```

**Backend**

```bash
.\mvnw.cmd clean package
```

Both builds completed successfully.

## Known Limitations

- The organization dashboard currently displays organization details and navigation options rather than complete event analytics.
- The landing page builder supports basic heading, description, highlights, banner image, colors, and font selection. Advanced section management and drag-and-drop reordering are not implemented.
- The registration form builder supports adding and displaying custom fields, but editing, deleting, and reordering existing fields are not implemented.
- Participant search on the frontend supports name, email, and registration number. Additional filtering is available through backend endpoints.
- Email confirmations and QR-code ticket generation are not implemented.
- The platform administrator panel is not implemented.
- Deployment has not been completed.

## Assumptions

- Each organization manages its own events.
- Visitors can access published events without authentication.
- Ticket availability decreases after a successful registration.
- Registration fields configured by an organization are displayed on the public registration page.
