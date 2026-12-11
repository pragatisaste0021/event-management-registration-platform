# Event Management & Registration Platform

A full-stack web application that allows organizations to create and manage events, publish customized public event pages, configure ticket categories, build dynamic registration forms, and manage event participants.

The platform provides organization authentication, event management, public registration, ticket availability tracking, participant management, CSV export, and email confirmation.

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
- JavaMailSender for email notifications

### Frontend
- React
- Vite
- JavaScript
- Axios
- React Router
- Bootstrap

## Features Implemented

### 1. Organization Authentication
- Organization signup and login.
- Secure password storage using BCrypt.
- JWT-based authentication.
- Protected APIs for authenticated organizations.
- Organization profile retrieval.
- Organization-specific access to events and registrations.

### 2. Event Management
- Create, view, update, and delete events.
- Store event details such as name, description, category, date, time, venue, location, and contact information.
- Publish and unpublish events.
- Generate unique event slugs.
- Access published events through public URLs.
- Ensure organizations can manage only their own events.

### 3. Ticket Category Management
- Create ticket categories for events.
- Configure ticket name, description, price, and total quantity.
- Set registration start and end dates.
- Track available ticket quantities.
- Display available ticket categories on public event pages.
- Automatically decrease ticket availability after successful registration.

### 4. Landing Page Builder
- Create and save a customized landing page for an event.
- Customize heading, description, highlights, banner image, colors, and font.
- Add, edit, remove, and reorder landing page sections.
- Supported sections include:
  - About the Event
  - Event Schedule
  - Speakers / Guests
  - Sponsors
  - Venue Details
  - FAQs
  - Contact Information
- Preview the landing page before saving.
- Display the customized landing page on the public event page.

### 5. Dynamic Registration Form
- Create custom registration fields for each event.
- Support nine field types:
  - TEXT
  - TEXTAREA
  - EMAIL
  - PHONE
  - NUMBER
  - DROPDOWN
  - RADIO
  - CHECKBOX
  - DATE
- Configure fields as required or optional.
- Add options for dropdown, radio, and checkbox fields.
- Edit and delete existing fields.
- Configure field display order.
- Render configured fields dynamically on the public registration page.
- Store custom field responses with attendee registrations.

### 6. Public Event Discovery and Registration
- Public Explore Events page accessible without login.
- Display all published events from different organizations.
- Show event name, category, description, date, venue, and banner image.
- Provide navigation to individual public event pages.
- Allow visitors to view event details and ticket categories.
- Display dynamically configured registration forms.
- Submit attendee information without requiring an account.
- Generate unique registration numbers.
- Validate ticket availability and registration dates.
- Automatically decrease available ticket quantity after successful registration.
- Send registration confirmation emails to attendees using Gmail SMTP.
- Provide organization login and signup links on the public homepage.

### 7. Participant Management
- View registrations for organization-owned events.
- Search participants using available search criteria.
- Filter registrations by ticket category.
- View attendee details and registration information.
- Export participant registration data as CSV.

## Project Structure

```text
EventPlatform/
│
├── backend/
│   └── event-platform/
│       ├── src/
│       │   └── main/
│       │       ├── java/com/addon/eventplatform/
│       │       │   ├── config/
│       │       │   ├── controller/
│       │       │   ├── dto/
│       │       │   ├── entity/
│       │       │   ├── enums/
│       │       │   ├── exception/
│       │       │   ├── mapper/
│       │       │   ├── repository/
│       │       │   ├── security/
│       │       │   ├── service/
│       │       │   └── service/impl/
│       │       │
│       │       └── resources/
│       │           └── application.properties.example
│       │
│       ├── .env.example
│       └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── ...
│   ├── package.json
│   └── vite.config.js
│
├── .gitignore
└── README.md
```

## Database Configuration

The application uses MySQL.

1. Install and start MySQL.
2. Create a database named `event_platform_db`.
3. Configure the database connection in:

   `backend/event-platform/src/main/resources/application.properties`

4. Configure your JWT secret in the same file.
5. Copy the email configuration template:

   `backend/event-platform/.env.example`

   to:

   `backend/event-platform/.env`

6. Add your Gmail SMTP credentials to the `.env` file.

The `.env` file should contain:

```properties
MAIL_USERNAME=your-gmail@gmail.com
MAIL_PASSWORD=your-google-app-password
```

Use a Gmail App Password for SMTP authentication.

**Important:** Never commit your actual `.env` or `application.properties` files to GitHub. The repository contains example configuration templates; use your own local credentials.

## Running the Application

### Prerequisites
- Java 21
- Maven (or use the included Maven Wrapper)
- Node.js and npm
- MySQL

### 1. Clone the Repository

```bash
git clone https://github.com/pragatisaste0021/event-management-registration-platform.git
```

Navigate into the project:

```bash
cd event-management-registration-platform
```

### 2. Configure the Backend

Navigate to:

```bash
cd backend/event-platform
```

Configure your local `application.properties` using `application.properties.example` as a reference.

Create the `.env` file using `.env.example` and configure your Gmail SMTP credentials.

Make sure MySQL is running and the `event_platform_db` database exists.

### 3. Run the Backend

From the `backend/event-platform` directory, run:

```bash
.\mvnw.cmd clean install
```

Then start the application:

```bash
.\mvnw.cmd spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

### 4. Run the Frontend

Open another terminal and navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

The frontend runs at:

```text
http://localhost:5173
```

## Important API Endpoints

| Module | Method | Endpoint | Description |
|---|---|---|---|
| Authentication | POST | `/api/auth/signup` | Organization signup |
| Authentication | POST | `/api/auth/login` | Organization login |
| Organization | GET | `/api/organizations/me` | Get logged-in organization |
| Events | POST | `/api/events` | Create event |
| Events | GET | `/api/events` | Get organization events |
| Events | GET | `/api/events/{id}` | Get event details |
| Events | PUT | `/api/events/{id}` | Update event |
| Events | DELETE | `/api/events/{id}` | Delete event |
| Events | PATCH | `/api/events/{id}/publish` | Publish event |
| Events | PATCH | `/api/events/{id}/unpublish` | Unpublish event |
| Public Events | GET | `/api/events/public/{slug}` | Get published event |
| Public Events | GET | `/api/events/public` | Get all published events |
| Tickets | POST | `/api/events/{eventId}/tickets` | Create ticket category |
| Tickets | GET | `/api/events/{eventId}/tickets` | Get event ticket categories |
| Public Tickets | GET | `/api/public/events/{slug}/tickets` | Get public ticket categories |
| Registration | POST | `/api/public/events/{slug}/tickets/{ticketCategoryId}/registrations` | Register attendee |
| Participants | GET | `/api/events/{eventId}/registrations` | Get event registrations |

Additional endpoints are implemented for landing page management, registration form field management, participant searching, category filtering, and CSV export.

## Security

- JWT-based authentication for protected APIs.
- BCrypt password hashing.
- Spring Security for request authorization.
- Stateless authentication.
- CORS configured for the React frontend.
- Public access restricted to authentication and public event/registration APIs.
- Organization-level ownership checks to prevent access to other organizations' events and registrations.
- Sensitive configuration and credentials excluded from version control.

## Build Verification

The following build commands were successfully executed during development:

**Backend**

```bash
.\mvnw.cmd clean package
```

**Frontend**

```bash
npm run build
```

## Known Limitations

- QR code generation for attendee registrations is not implemented.
- Dashboard analytics and event performance charts are not implemented.
- Advanced drag-and-drop reordering for landing page sections is not implemented.
- Date-based filtering for participant registrations is not implemented.
- A separate admin panel is not implemented.
- Deployment to a cloud hosting platform is not completed.
- Registration field validation currently focuses on required fields; advanced type-specific validation can be improved.
- Ticket availability updates can be further strengthened for high-concurrency registration scenarios.

## Assumptions

- Each organization manages its own events and registrations.
- Only published events are accessible through public event pages.
- Attendees can register without creating an account.
- Ticket availability is updated after a successful registration.
- Registration confirmation emails are sent to the attendee's provided email address.
- Organization accounts are responsible for maintaining accurate event and ticket information.

## Test Credentials

Create an organization account using the signup page to access the application.

Use the registered organization email and password to log in.


## Demo Videos

### Part 1 – Event Management Platform
[Watch Demo Video 1](https://youtu.be/bj7nujCBsH8)

### Part 2 – Event Management Platform
[Watch Demo Video 2](https://youtu.be/guKvZy87xu0)

