# LogiMind AI – AI-Powered Logistics Management Platform

LogiMind AI is a full-stack logistics management platform that combines shipment lifecycle management with AI-assisted exception analysis and human-in-the-loop decision-making.

Built using Java, Spring Boot, React, PostgreSQL and the OpenAI API, the platform enables logistics operators to manage shipments, identify operational issues, assess exception severity and review intelligent corrective-action recommendations.

## Business Problem

Logistics operations frequently encounter unexpected disruptions, including:

- Shipment delays and vehicle breakdowns
- Incorrect delivery addresses
- Cargo damage
- Missing or incorrect documentation
- Operational exceptions requiring manual intervention

LogiMind AI addresses these challenges by combining traditional shipment management with AI-assisted exception analysis while maintaining human oversight.

## Key Features

### Shipment Management

- Create, retrieve, update and delete shipments
- Track shipment lifecycle status
- View shipment records through a centralized dashboard
- Validate shipment input
- Centralized REST API exception handling

### AI-Powered Exception Management

- Natural-language shipment exception reporting
- OpenAI LLM integration
- Context-aware exception classification
- LOW, MEDIUM and HIGH priority assessment
- AI-generated corrective-action recommendations
- Controlled, read-only function calling
- Structured JSON response validation
- Human approval and rejection workflow

### Security and Reliability

- Spring Security authentication
- Password encoding
- CSRF protection
- Environment-based secret management
- AI output validation
- Prompt injection mitigation through system instructions
- Optimistic locking for concurrent exception reviews

### DevOps and Testing

- Dockerized full-stack application
- PostgreSQL database container
- Multi-stage Docker builds
- GitHub Actions continuous integration
- Automated unit and controller tests
- JaCoCo code coverage reporting

## Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | React, Vite, JavaScript, HTML, CSS |
| Backend | Java 21, Spring Boot, Spring MVC |
| Persistence | Spring Data JPA, Hibernate |
| Database | PostgreSQL, Oracle Database support |
| AI Integration | OpenAI API, LLM, Function Calling |
| Security | Spring Security, CSRF |
| API Communication | REST APIs, JSON, Java HttpClient |
| Testing | JUnit 5, Mockito, Spring MockMvc |
| Code Coverage | JaCoCo |
| Build Tools | Maven, npm |
| Containerization | Docker, Docker Compose |
| CI/CD | GitHub Actions |
| Version Control | Git, GitHub |

## System Architecture

The application follows an MVC-inspired architecture combined with a layered Spring Boot backend.

```text
                 Logistics Operator
                         |
                         v
                  React Frontend
                      (View)
                         |
                    REST / JSON
                         |
                         v
                  Spring Security
                         |
                         v
              Spring MVC Controllers
                 /               \
                v                 v
      ShipmentController    ExceptionController
                |                 |
                v                 v
        ShipmentService        AiService
                |                 |
                |                 v
                |             OpenAI API
                |                 |
                |          Response Validation
                |                 |
                v                 v
       ShipmentRepository  ExceptionRepository
                 \               /
                  v             v
              Spring Data JPA / Hibernate
                         |
                         v
                  PostgreSQL Database
```

### Model

Java entities, business services and repositories manage shipment records, exception information and persistent data.

### View

The React frontend provides an interactive operations dashboard, shipment creation forms, shipment status management and AI recommendation review.

### Controller

Spring Boot REST controllers receive HTTP requests, coordinate backend operations and return structured JSON responses.

## AI Exception Analysis Workflow

1. The operator selects an existing shipment.
2. The operator enters an exception description.
3. The backend retrieves the selected shipment.
4. AiService sends the issue description and system instructions to OpenAI.
5. The model requests the read-only get_shipment function.
6. The backend returns the selected shipment's status.
7. OpenAI generates a structured exception analysis.
8. Java validates the returned category, priority and recommendation.
9. The exception is stored for human review.
10. The operator approves or rejects the recommendation.

The AI provides decision support and does not independently execute shipment modifications.

## AI Classification

### Supported Exception Categories

| Category | Description |
|---|---|
| DELAY | Shipment delays and transportation disruptions |
| ADDRESS | Incorrect or incomplete delivery addresses |
| DAMAGE | Cargo or packaging damage |
| DOCUMENTATION | Missing or incorrect shipment documentation |
| OTHER | Other operational exceptions |

### Supported Priority Levels

| Priority | Illustrative Meaning |
|---|---|
| LOW | Minor operational impact |
| MEDIUM | Moderate disruption requiring attention |
| HIGH | Significant disruption requiring urgent attention |

Priority classification currently relies on the LLM's contextual understanding of the issue description and shipment status.

The backend validates supported priority values but does not currently enforce deterministic severity thresholds.

### Example AI Response

Input:

```text
The shipment is delayed by 48 hours due to a vehicle
breakdown. A replacement vehicle has not been assigned.
```

Illustrative response:

```json
{
  "category": "DELAY",
  "priority": "HIGH",
  "recommendation": "Arrange alternative transportation and notify the customer about the expected delay."
}
```

The recommendation is subject to human review.

## AI Safety and Validation

The AI integration includes several safeguards:

- System instructions distinguish trusted application instructions from untrusted user input.
- Function calling is restricted to retrieving the selected shipment's status.
- The backend verifies the requested function name.
- AI responses must contain supported categories and priority values.
- Recommendations must be non-empty and limited to 1,000 characters.
- API credentials are supplied through environment configuration.
- Invalid AI responses are rejected.
- Human operators retain control over review decisions.

## REST API Endpoints

### Shipment Management

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/shipments | Create shipment |
| GET | /api/shipments | Retrieve all shipments |
| GET | /api/shipments/{id} | Retrieve shipment by ID |
| PUT | /api/shipments/{id}/status | Update shipment status |
| DELETE | /api/shipments/{id} | Delete shipment |
| GET | /api/health | Application health endpoint |

### AI Exception Management

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/exceptions | Analyze shipment exception |
| GET | /api/exceptions | Retrieve exception records |
| PATCH | /api/exceptions/{id}/decision | Submit human review decision |

## Example: Create Shipment

POST /api/shipments

```json
{
  "trackingNumber": "LM1001",
  "origin": "Virginia",
  "destination": "New York",
  "status": "CREATED"
}
```

### Supported Shipment Statuses

- CREATED
- IN_TRANSIT
- DELIVERED
- CANCELLED

### Supported Exception Review States

- PENDING
- APPROVED
- REJECTED

## Project Structure

```text
logimind-ai-logistics-platform/
|
|-- backend/
|   |-- src/main/java/com/logimind/backend/
|   |   |-- ai/
|   |   |   |-- AiService.java
|   |   |   |-- ExceptionCase.java
|   |   |   |-- ExceptionController.java
|   |   |   |-- ExceptionRepository.java
|   |   |-- config/
|   |   |-- controller/
|   |   |-- model/
|   |   |-- repository/
|   |   |-- service/
|   |-- src/main/resources/
|   |-- src/test/
|   |-- pom.xml
|
|-- frontend/
|   |-- src/
|   |   |-- main.jsx
|   |   |-- style.css
|   |-- package.json
|   |-- index.html
|
|-- .github/workflows/
|-- Dockerfile
|-- compose.yaml
|-- .env.example
|-- .gitignore
|-- .dockerignore
|-- DEPLOY.md
|-- README.md
```

## Local Setup

### Prerequisites

- Docker Desktop
- Git
- OpenAI API key for AI exception analysis
- Visual Studio Code (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/manishshaik25-sudo/logimind-ai-logistics-platform.git

cd logimind-ai-logistics-platform
```

### 2. Configure Environment Variables

Create a local .env file using .env.example as a template.

Windows PowerShell:

```powershell
Copy-Item .env.example .env
```

Configure the following variables:

```env
DB_PASSWORD=your-secure-database-password
APP_PASSWORD=your-secure-operator-password
OPENAI_API_KEY=your-openai-api-key
OPENAI_MODEL=gpt-4.1-mini
```

Never commit actual credentials or the .env file to GitHub.

### 3. Build and Start the Application

Ensure Docker Desktop is running.

```bash
docker compose up -d --build
```

### 4. Verify Running Containers

```bash
docker compose ps
```

### 5. Access the Application

Open the application using the host port configured in compose.yaml.

Default configuration:

```text
http://localhost:8080
```

If port 8080 is occupied, configure an alternative host port such as 8081.

### 6. Stop the Application

```bash
docker compose down
```

The PostgreSQL named volume preserves database records across normal container restarts.

For additional configuration and deployment instructions, see [DEPLOY.md](DEPLOY.md).

## Testing

The project includes automated tests covering shipment operations, controller behavior and AI response validation.

### Run Backend Tests

```powershell
cd backend
.\mvnw.cmd test
```

### Generate Code Coverage

```powershell
.\mvnw.cmd clean verify
```

### View JaCoCo Report

```powershell
Start-Process ".\target\site\jacoco\index.html"
```

### Historical Coverage Snapshot

| Component | Instruction Coverage |
|---|---|
| Overall | 77% |
| Controller | 91% |
| Service | 90% |

These figures represent an earlier development snapshot. Current coverage should be measured after running the latest test suite.

## Continuous Integration

GitHub Actions automates project verification through:

- Maven compilation
- Automated backend testing
- JaCoCo coverage report generation
- Full-stack Docker image builds
- Pull request validation

The multi-stage Docker build compiles the React frontend and packages its production assets with the Spring Boot application.

## Engineering Highlights

- Separation of concerns using layered architecture
- RESTful API design
- Dependency injection
- Object-relational mapping
- Relational database persistence
- LLM integration using Java HttpClient
- Controlled AI function calling
- Structured AI output validation
- Human-in-the-loop decision-making
- Containerized application infrastructure
- Automated testing and continuous integration

## Current Limitations

LogiMind AI is currently a functional development prototype.

- AI priority classification is not deterministic.
- Shipment context provided to the AI is limited to shipment status and the reported issue.
- AI recommendations require human evaluation.
- Prompt-based safeguards do not eliminate all prompt injection risks.
- Production-scale performance and security testing are pending.
- Predictive delay forecasting and route optimization are not currently implemented.

## Future Enhancements

- Deterministic priority classification engine
- Shipment status history and tracking events
- Expanded shipment context for AI analysis
- Role-based access control
- Request and response DTOs
- AI-powered delay prediction
- Intelligent route optimization
- Event-driven architecture using Apache Kafka
- Retrieval-Augmented Generation (RAG)
- Cloud deployment
- Application monitoring and observability
- Expanded integration and end-to-end testing

## Project Status

Active development — AI-enabled full-stack prototype.

## Author

**Manish Shaik**

Software Engineer | Java | Spring Boot | React | REST APIs | AI Integration

- GitHub: [manishshaik25-sudo](https://github.com/manishshaik25-sudo)
- LinkedIn: [Manish Shaik](https://www.linkedin.com/in/manish-shaik/)

---

LogiMind AI demonstrates how enterprise logistics workflows can be enhanced through modern full-stack engineering, controlled AI integration and human-centered decision-making.
