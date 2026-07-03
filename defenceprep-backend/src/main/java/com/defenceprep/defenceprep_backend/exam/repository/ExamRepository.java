package com.defenceprep.defenceprep_backend.exam.repository;

import com.defenceprep.defenceprep_backend.exam.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExamRepository extends JpaRepository<Exam, Long> {

    Optional<Exam> findByExamCode(String examCode);

    Optional<Exam> findByName(String name);

    boolean existsByExamCode(String examCode);

    boolean existsByName(String name);
}