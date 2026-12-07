DASHBOARD:
<img width="1895" height="968" alt="sb-opi" src="https://github.com/user-attachments/assets/34cbd87e-1a4e-48e7-b6e7-b3dcc0b916e5" />

ADD STUDENT:
<img width="1911" height="973" alt="sb-opii" src="https://github.com/user-attachments/assets/074b612c-9060-4ef4-86d6-7c93f13a9f6e" />


UPDATE RECORD:
<img width="1912" height="967" alt="sb-opiv" src="https://github.com/user-attachments/assets/56e41892-2a67-4819-b365-6ed5f4513090" />


FILTER BY MINIMUM MARKS:
<img width="1918" height="973" alt="sb-opiii" src="https://github.com/user-attachments/assets/ecf99b56-44b4-4dec-b076-97a649b996d2" />


DELETE RECORD:
<img width="1915" height="967" alt="sb-opv" src="https://github.com/user-attachments/assets/473e2193-3675-4eb6-99af-f2bbbf0f5ac2" />


SHOW ALL RECORDS:
<img width="1893" height="966" alt="sb-opvi" src="https://github.com/user-attachments/assets/48c081d5-22a2-49b6-a8ae-4f4a296530cc" />



# Student Mark Management System

## 📌 Project Description

The **Student Mark Management System** is a web-based application developed using Spring Boot to manage student examination marks efficiently. It allows users to add, view, search, filter, update, and manage student mark records through a simple and user-friendly interface.

The system also provides features to identify top scorers and filter student records based on marks and subjects.

## 🚀 Live Demo

[Click here to view the Student Mark Management System](https://sbstudentmarkmanagement-production.up.railway.app/)

## ✨ Features

- Add student mark details.
- View all student records.
- Search students by subject.
- Filter students based on minimum marks.
- Display top-scoring students.
- View student grades and examination dates.
- Update student mark records.
- Delete student mark records.
- Simple and user-friendly interface.
- Input validation for student details and marks.

## 🛠️ Technologies Used

- **Backend:** Java, Spring Boot
- **Frontend:** HTML, CSS, JavaScript
- **Database:** MySQL
- **ORM:** Spring Data JPA, Hibernate
- **Build Tool:** Maven
- **Deployment:** Railway
- **Version Control:** Git and GitHub

## 🔗 API Endpoints

**Base URL:** `https://sbstudentmarkmanagement-production.up.railway.app`

| No. | Operation | HTTP Method | Endpoint |
|---|---|---|---|
| 1 | Add Student Mark | POST | `/api/v1/marks` |
| 2 | Display All Marks | GET | `/api/v1/marks` |
| 3 | Get Mark By ID | GET | `/api/v1/marks/{studentId}` |
| 4 | Update Student Mark | PUT | `/api/v1/marks/{studentId}` |
| 5 | Delete Student Mark | DELETE | `/api/v1/marks/{studentId}` |
| 6 | Filter by Minimum Marks | GET | `/api/v1/marks/reports/threshold?minMarks=75` |
| 7 | Search by Subject | GET | `/api/v1/marks/reports/subject?subject=maths` |
| 8 | Get Top Scorers | GET | `/api/v1/marks/reports/top?limit=3` |

## ⚙️ How It Works

1. Enter the student's name.
2. Enter the subject name.
3. Enter the marks obtained (0–100).
4. Select the examination date.
5. Save the student record.
6. View all student records.
7. Search students by subject.
8. Filter students based on minimum marks.
9. Identify top-scoring students.
10. Update or delete student records when required.

## 🎯 Objective

The main objective of this project is to simplify student mark management, reduce manual record-keeping, and provide an efficient way to access and manage examination results.

## 🔮 Future Enhancements

- Student login and authentication.
- Generate student mark reports.
- Download results as PDF.
- Graphical representation of student performance.
- Admin dashboard for managing student records.

---

**Developed using Java Spring Boot, HTML, CSS, JavaScript, and MySQL.**





