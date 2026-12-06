package com.student.studentmarkmanagement.service;

import java.util.List;

import com.student.studentmarkmanagement.dto.StudentMarkDTO;

public interface MarkService {
    StudentMarkDTO createMark(StudentMarkDTO dto);
    List<StudentMarkDTO> getAllMarks();
    StudentMarkDTO getMarkById(Long id);
    StudentMarkDTO updateMark(Long id, StudentMarkDTO dto);
    void deleteMark(Long id);
}
