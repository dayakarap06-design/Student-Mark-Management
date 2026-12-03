
# Student Mark Management System

## 📌 Project Description
The **Student Mark Management System** is a web-based application developed using Spring Boot to manage student examination marks efficiently. It allows users to add, view, search, filter, and manage student mark records through a simple and user-friendly interface.

The system also provides features to identify top scorers and filter student records based on marks and subjects.

## 🚀 Live Demo
[Click here to view the Student Mark Management System](https://student-mark-management-production.up.railway.app/)

## ✨ Features
- Add student mark details.
- View all student records.
- Search students by subject.
- Filter students based on minimum marks.
- Display top-scoring students.
- View student grades and examination dates.
- Update and delete student mark records.
- Simple and user-friendly interface.
- Input validation for student details and marks.

## 🛠️ Technologies Used
- **Backend:** Java, Spring Boot
- **Frontend:** HTML, CSS, JavaScript, Bootstrap
- **Database:** MySQL
- **Deployment:** Railway
- **Build Tool:** Maven

## 🔗 API Endpoints

**Base URL (Deployed):**
`https://student-mark-management-production.up.railway.app`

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

### Sample Request Body (POST / PUT)

```json
{
  "studentName": "Asha",
  "subject": "Maths",
  "marks": 92,
  "examDate": "2026-11-10"
}
```

### Example API URLs

**Add Student Mark (POST)**

`https://student-mark-management-production.up.railway.app/api/v1/marks`

**Display All Marks (GET)**

`https://student-mark-management-production.up.railway.app/api/v1/marks`

**Get Student By ID (GET)**

`https://student-mark-management-production.up.railway.app/api/v1/marks/1`

**Update Student Mark (PUT)**

`https://student-mark-management-production.up.railway.app/api/v1/marks/1`

**Delete Student Mark (DELETE)**

`https://student-mark-management-production.up.railway.app/api/v1/marks/1`

**Filter by Minimum Marks (GET)**

`https://student-mark-management-production.up.railway.app/api/v1/marks/reports/threshold?minMarks=75`

**Search by Subject (GET)**

`https://student-mark-management-production.up.railway.app/api/v1/marks/reports/subject?subject=maths`

**Get Top Scorers (GET)**

`https://student-mark-management-production.up.railway.app/api/v1/marks/reports/top?limit=3`

## ⚙️ How It Works
1. Enter the student's name.
2. Enter the subject name.
3. Enter the marks obtained (0–100).
4. Select the examination date.
5. Save the record.
6. View, search, filter, update, or delete student records.

## 🎯 Objective
The main objective of this project is to simplify student mark management, reduce manual record-keeping, and provide an efficient way to access and manage examination results.

## 🔮 Future Enhancements
- Student login and authentication.
- Generate student mark reports.
- Download results as PDF.
- Graphical representation of student performance.



<img width="1908" height="971" alt="sb1" src="https://github.com/user-attachments/assets/5d4f213c-d68b-4010-b61a-c2a3444d972f" />


<img width="1911" height="953" alt="sb_2" src="https://github.com/user-attachments/assets/df8b8b5d-1243-48e7-bd9a-4a3cac78f220" />



<img width="1881" height="971" alt="sb_3" src="https://github.com/user-attachments/assets/2c2628d2-0f8f-428d-b4e3-abd915566a3e" />




<img width="1906" height="971" alt="sb4" src="https://github.com/user-attachments/assets/7a8a4c9f-ffb0-410a-86ee-89405c1b8347" />



<img width="1900" height="963" alt="sb5" src="https://github.com/user-attachments/assets/9196528a-e0b2-44e6-aede-c953eef4a4af" />






