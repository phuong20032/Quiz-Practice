# Quiz Practice Platform

A full-stack quiz learning platform built with Java Servlets, JSP, and SQL Server. Students browse subjects, take timed quizzes, review detailed results, and track their attempt history. Instructors manage subjects, lessons, questions, and users from an admin dashboard.

## Features

**For students**
- Browse subjects and lessons, enroll in courses
- Take timed quizzes with per-question navigation
- Instant result breakdown with correct/incorrect answers
- Attempt history and progress tracking per subject

**For admins**
- CRUD management for subjects, lessons, quizzes, and questions
- Bulk-import questions from Excel (Apache POI)
- User management and per-user attempt statistics
- Dashboard overview of platform activity

**Auth**
- Email/password registration with email verification
- Password reset via emailed codes
- Google OAuth sign-in
- Role-based access (student vs. admin) enforced by a servlet filter

## Tech Stack

| Layer | Technology |
|---|---|
| Frontend | JSP, JSTL, HTML/CSS/JavaScript |
| Backend | Java Servlets (controller per action), servlet filters |
| Data access | JDBC DAO layer |
| Database | Microsoft SQL Server |
| Integrations | Google OAuth, JavaMail (SMTP), Apache POI (Excel) |
| Build | Apache Ant (`build.xml`), NetBeans project |

## Project Structure

```
src/java/
  controller/   Servlets — one per user/admin action
  dal/          DAOs — all SQL Server access
  model/        DTOs
  filter/       LoginFilter — guards admin routes
  Utils/        Email, password encoding, Excel import
web/            JSP views, static assets, WEB-INF/web.xml
sql/DB.sql      Database schema script
lib/            Dependency jars (no Maven — Ant project)
nbproject/      NetBeans project files
```

## Getting Started

**Prerequisites**
- JDK 8+
- Apache Tomcat 9+
- Microsoft SQL Server (or SQL Server Express)
- NetBeans (optional — `build.xml` also works standalone)

**Setup**

1. Create the database by running `sql/DB.sql` in SQL Server Management Studio (or `sqlcmd`).
2. Update the connection settings in `src/java/dal/DBContext.java` (server, database name, credentials).
3. Build and deploy:
   - NetBeans: open the project and run, or
   - Ant: `ant` (produces a WAR in `build/web/`), then deploy to Tomcat.
4. Open `http://localhost:8080/<app-name>/` in the browser.

> The app expects the database name `SWP391_G4` by default — rename it in both `DBContext.java` and `sql/DB.sql` if needed.

## Notes

- Passwords are hashed with a salted SHA-1 digest before storage.
- Admin routes are protected by `LoginFilter`, which checks the session role.
- Excel question import validates each row and reports errors without failing the whole batch.
