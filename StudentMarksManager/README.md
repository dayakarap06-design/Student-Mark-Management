# Student Mark Management System REST API (Spring Boot)

## Run
1. Install JDK 17+, Maven and MySQL (running on localhost:3306).
2. Open `src/main/resources/application.properties` and set `spring.datasource.password`
   (change username/url if needed). Database `student_marks_db` and table `StudentMarks` are auto-created.
3. `mvn spring-boot:run` (or import as a Maven project in IntelliJ/Eclipse/STS and run `StudentMarkApplication`).

## Endpoints (base: http://localhost:8080)
| Operation | Method | Path |
|---|---|---|
| MarkAdd | POST | /api/v1/marks |
| MarkDisplay | GET | /api/v1/marks |
| MarkGetById | GET | /api/v1/marks/{studentId} |
| MarkUpdate | PUT | /api/v1/marks/{studentId} |
| MarkDelete | DELETE | /api/v1/marks/{studentId} |
| Rep: Threshold | GET | /api/v1/marks/reports/threshold?minMarks=75 |
| Rep: Subject | GET | /api/v1/marks/reports/subject?subject=maths |
| Rep: TopScorers | GET | /api/v1/marks/reports/top?limit=3 |

Sample POST body:
{ "studentName": "Asha", "subject": "Maths", "marks": 92, "examDate": "2026-11-10" }
