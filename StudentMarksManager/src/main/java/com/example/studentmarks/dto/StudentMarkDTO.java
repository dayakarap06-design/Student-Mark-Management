package com.example.studentmarks.dto;

import java.time.LocalDate;

public class StudentMarkDTO {

    private Integer studentId;
    private String studentName;
    private String subject;
    private Integer marks;
    private LocalDate examDate;

    public StudentMarkDTO() {
    }

    public StudentMarkDTO(Integer studentId, String studentName, String subject, Integer marks, LocalDate examDate) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.examDate = examDate;
    }

    public Integer getStudentId() { return studentId; }
    public void setStudentId(Integer studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public Integer getMarks() { return marks; }
    public void setMarks(Integer marks) { this.marks = marks; }

    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }
}
