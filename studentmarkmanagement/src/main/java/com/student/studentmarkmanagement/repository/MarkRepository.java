package com.student.studentmarkmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.studentmarkmanagement.entity.StudentMark;

@Repository
public interface MarkRepository extends JpaRepository<StudentMark, Long> {
}
