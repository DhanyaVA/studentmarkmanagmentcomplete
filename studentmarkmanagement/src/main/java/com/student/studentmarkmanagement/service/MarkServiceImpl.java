package com.student.studentmarkmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.student.studentmarkmanagement.dto.StudentMarkDTO;
import com.student.studentmarkmanagement.entity.StudentMark;
import com.student.studentmarkmanagement.repository.MarkRepository;

@Service
@Transactional
public class MarkServiceImpl implements MarkService {

    private final MarkRepository markRepository;

    public MarkServiceImpl(MarkRepository markRepository) {
        this.markRepository = markRepository;
    }

    @Override
    public StudentMarkDTO createMark(StudentMarkDTO dto) {
        StudentMark saved = markRepository.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getAllMarks() {
        return markRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentMarkDTO getMarkById(Long id) {
        return toDto(findMark(id));
    }

    @Override
    public StudentMarkDTO updateMark(Long id, StudentMarkDTO dto) {
        StudentMark mark = findMark(id);
        mark.setStudentId(dto.getStudentId());
        mark.setStudentName(dto.getStudentName());
        mark.setSubject(dto.getSubject());
        mark.setMarks(dto.getMarks());
        mark.setExamDate(dto.getExamDate());
        return toDto(markRepository.save(mark));
    }

    @Override
    public void deleteMark(Long id) {
        markRepository.delete(findMark(id));
    }

    private StudentMark findMark(Long id) {
        return markRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Mark record not found: " + id));
    }

    private StudentMark toEntity(StudentMarkDTO dto) {
        return new StudentMark(dto.getStudentId(), dto.getStudentName(), dto.getSubject(),
                dto.getMarks(), dto.getExamDate());
    }

    private StudentMarkDTO toDto(StudentMark mark) {
        StudentMarkDTO dto = new StudentMarkDTO();
        dto.setId(mark.getId());
        dto.setStudentId(mark.getStudentId());
        dto.setStudentName(mark.getStudentName());
        dto.setSubject(mark.getSubject());
        dto.setMarks(mark.getMarks());
        dto.setExamDate(mark.getExamDate());
        return dto;
    }
}
