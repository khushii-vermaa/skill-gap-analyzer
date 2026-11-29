# 🎓 Skill-Gap Analyzer for Placement Readiness

[![Live Demo](https://img.shields.io/badge/Live%20Demo-Vercel-000000?style=for-the-badge&logo=vercel&logoColor=white)](https://skill-gap-analyzer-opal.vercel.app)
[![Backend API](https://img.shields.io/badge/API-Render-46E3B7?style=for-the-badge&logo=render&logoColor=white)](https://skill-gap-analyzer-uee7.onrender.com/api/skills)
[![Database](https://img.shields.io/badge/Database-TiDB%20Cloud-0052CC?style=for-the-badge&logo=mysql&logoColor=white)](https://tidbcloud.com)

A full-stack, production-ready web application designed for engineering colleges to help students identify their skill gaps against industry benchmarks, track learning progress, and prepare for placement interviews.

---

## 🌐 Live Deployment Links

- **Frontend Web App:** [https://skill-gap-analyzer-opal.vercel.app](https://skill-gap-analyzer-opal.vercel.app)
- **Backend API (Spring Boot):** [https://skill-gap-analyzer-uee7.onrender.com](https://skill-gap-analyzer-uee7.onrender.com)
- **Database Engine:** Managed TiDB Serverless (MySQL 8.0 Compatible)

---

## 🚀 Key Features

- **Automated Weighted Skill-Gap Calculation:** Computes readiness score (`0–100%`) using weighted proficiency matching formulas.
- **Role-Based Portals:**
  - **Student Portal:** Self-assess skills, explore 10+ industry job roles, view personalized radar charts, generate step-by-step learning roadmaps, and track readiness milestones.
  - **Admin & Placement Officer Portal:** Institution-wide telemetry, student directory, skill and role management, and readiness analytics.
- **Dynamic Cyber Dark & Crisp Light Modes:** 1-click theme switching with high-contrast daylight text and GitHub/LeetCode dark aesthetics.
- **Zero-Config Cloud Auto-Seeding:** Automatically seeds skills, categories, and test accounts on first cloud boot.

---

## 🔑 Demo Credentials

| Role | Email | Password | Access Level |
|:-----|:------|:---------|:-------------|
| **Admin** | `admin@skillgap.edu` | `Admin@123` | Full administrative control & analytics |
| **Student** | `aarav@student.edu` | `Student@123` | Student dashboard & roadmap |
| **Student** | `lesgoyash@gmail.com` | `Student@123` | Student dashboard & roadmap |
| **Student** | `kverma_be24@student.edu` | `Student@123` | Student dashboard & roadmap |

---

## 🛠️ Technology Stack

| Layer | Technology |
|:------|:-----------|
| **Frontend** | React 18, Vite, Tailwind CSS, Lucide Icons, Recharts, React Router DOM, Axios |
| **Backend** | Java 21, Spring Boot 3.2.5, Spring Data JPA, Hibernate ORM, BCrypt Security |
| **Database** | MySQL 8.0 / TiDB Cloud Serverless |
| **Hosting & CI/CD** | Vercel (Frontend), Render (Containerized Backend via Docker), GitHub Actions |

---

## 📁 Project Structure

```
skill-gap-analyzer/
├── frontend/               # React + Vite client SPA
│   ├── src/
│   │   ├── components/     # UI widgets, layout, navigation, and badges
│   │   ├── context/        # Auth and Light/Dark Theme providers
│   │   ├── pages/          # Student and Admin dashboard views
│   │   └── services/       # Axios API client integrations
│   └── vercel.json         # SPA routing rewrites for Vercel
├── backend/                # Java Spring Boot REST API
│   ├── src/main/java/      # Entities, Controllers, Services, DTOs, and Config
│   ├── Dockerfile          # Multi-stage production container build
│   └── pom.xml             # Maven dependencies
├── database/               # SQL seed datasets and migration scripts
└── README.md
```

---

## Setup & Run Instructions

### Prerequisites

- Java 21 (Temurin/OpenJDK)
- Maven 3.9+ (or use `mvnw.cmd` wrapper)
- Node.js 18+ and npm
- MySQL 8.0

### Step 1: Create the Database

Open MySQL Workbench or any MySQL client and run:

```sql
CREATE DATABASE IF NOT EXISTS skill_gap_analyzer;
```

### Step 2: Configure Backend

Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/skill_gap_analyzer
spring.datasource.username=root
spring.datasource.password=root   # <-- Change to your MySQL password
```

### Step 3: Start the Backend

```bash
cd backend

# Using Maven Wrapper (downloads Maven automatically):
.\mvnw.cmd spring-boot:run

# Or if Maven is installed globally:
mvn spring-boot:run
```

> Tables are **auto-created** by Hibernate on first run (`ddl-auto=update`).  
> Backend runs at **http://localhost:8080**

### Step 4: Load Sample Data

After the backend starts and tables are created, load the seed data:

**Using MySQL Workbench:** Open `database/sample-data.sql` and execute it.

**Using MySQL CLI:**
```bash
"C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p skill_gap_analyzer < database\sample-data.sql
```

### Step 5: Start the Frontend

```bash
cd frontend
npm install          # Only needed first time
npm run dev
```

Frontend runs at **http://localhost:5173**

---

## Skill-Gap Algorithm

The readiness score is calculated using a **weighted formula**:

**Proficiency Mapping:**
| Level | Score |
|-------|-------|
| BEGINNER | 1 |
| INTERMEDIATE | 2 |
| ADVANCED | 3 |
| EXPERT | 4 |

**Per-Skill Match Percentage:**
```
Match% = min(100, (studentScore / requiredScore) × 100)
```
- If skill is MISSING → Match% = 0%
- If student proficiency ≥ required → MATCHED (capped at 100%)
- If student proficiency < required → NEEDS_IMPROVEMENT

**Overall Readiness Score:**
```
Readiness = SUM(Match%_i × Weight_i) / SUM(Weight_i)
```

---

## REST API Endpoints

### Auth
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/login` | Login |
| POST | `/api/auth/register` | Register student |

### Students
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | List all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student profile |
| PATCH | `/api/students/{id}/status` | Activate/deactivate |

### Skills & Categories
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/categories` | List categories |
| POST | `/api/categories` | Create category |
| PUT | `/api/categories/{id}` | Update category |
| DELETE | `/api/categories/{id}` | Delete category |
| GET | `/api/skills` | List skills |
| POST | `/api/skills` | Create skill |
| PUT | `/api/skills/{id}` | Update skill |
| DELETE | `/api/skills/{id}` | Delete skill |

### Student Skills
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/student-skills/{studentId}` | Get student's skills |
| POST | `/api/student-skills` | Add skill |
| PUT | `/api/student-skills/{id}` | Update skill |
| DELETE | `/api/student-skills/{id}` | Remove skill |

### Job Roles
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/job-roles` | List job roles |
| GET | `/api/job-roles/{id}` | Get job role |
| POST | `/api/job-roles` | Create job role |
| PUT | `/api/job-roles/{id}` | Update job role |
| DELETE | `/api/job-roles/{id}` | Delete job role |
| GET | `/api/job-roles/{id}/skills` | Get skill requirements |
| POST | `/api/job-roles/{id}/skills` | Add requirement |
| PUT | `/api/job-roles/requirements/{id}` | Update requirement |
| DELETE | `/api/job-roles/requirements/{id}` | Delete requirement |

### Analysis & Assessments
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/analysis/{studentId}/{jobRoleId}` | Run skill-gap analysis |
| GET | `/api/analysis/{assessmentId}` | Get analysis result |
| GET | `/api/analysis/{assessmentId}/details` | Get detailed results |
| GET | `/api/assessments` | List all assessments |
| GET | `/api/assessments/student/{studentId}` | Student's assessments |
| GET | `/api/assessments/student/{studentId}/latest` | Latest assessment |

### Roadmaps
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/roadmaps/generate/{assessmentId}` | Generate roadmap |
| GET | `/api/roadmaps/student/{studentId}` | Student's roadmaps |
| GET | `/api/roadmaps/{id}` | Get roadmap |
| GET | `/api/roadmaps/{id}/tasks` | Get tasks |
| PUT | `/api/roadmaps/tasks/{id}` | Update task status |

### Learning Resources
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/resources` | List resources |
| GET | `/api/resources/skill/{skillId}` | Resources by skill |
| POST | `/api/resources` | Create resource |
| PUT | `/api/resources/{id}` | Update resource |
| DELETE | `/api/resources/{id}` | Delete resource |

### Dashboard & Reports
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dashboard/admin` | Admin dashboard stats |
| GET | `/api/dashboard/student/{studentId}` | Student dashboard |
| GET | `/api/reports/summary` | Summary stats |
| GET | `/api/reports/job-roles` | Job role report |
| GET | `/api/reports/skills` | Skills gap report |
| GET | `/api/reports/readiness` | Readiness distribution |

---

## User Roles

### Admin
- Manage students, skills, job roles, learning resources
- View analytics, reports, and assessment history
- Configure skill requirements per job role with weights

### Student
- Create profile and add skills with proficiency levels
- Select target job role and run skill-gap analysis
- View readiness score, matched/missing/improvement skills
- Generate personalized learning roadmap
- Track progress and mark tasks complete
- View assessment history and score trend

---

## Build for Production

```bash
# Backend JAR
cd backend
.\mvnw.cmd clean package -DskipTests
java -jar target/skill-gap-analyzer-0.0.1-SNAPSHOT.jar

# Frontend production build
cd frontend
npm run build
# Serve dist/ with any static file server
```
