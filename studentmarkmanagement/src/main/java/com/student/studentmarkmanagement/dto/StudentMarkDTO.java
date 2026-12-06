package com.student.studentmarkmanagement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class StudentMarkDTO {

    private Long id;

    @NotBlank
    private String studentId;

    @NotBlank
    @Pattern(regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$", message = "Student name must contain letters only, with single spaces between names")
    private String studentName;

    @NotBlank
    private String subject;

    @NotNull
    @Min(0)
    @Max(100)
    private Double marks;

    @NotNull
    private LocalDate examDate;

    public StudentMarkDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public Double getMarks() { return marks; }
    public void setMarks(Double marks) { this.marks = marks; }
    public LocalDate getExamDate() { return examDate; }
    public void setExamDate(LocalDate examDate) { this.examDate = examDate; }
}
