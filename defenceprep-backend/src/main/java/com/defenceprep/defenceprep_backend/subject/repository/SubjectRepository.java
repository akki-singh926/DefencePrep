package com.defenceprep.defenceprep_backend.subject.repository;

import com.defenceprep.defenceprep_backend.subject.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

    Optional<Subject> findBySubjectCode(String subjectCode);

    boolean existsBySubjectCode(String subjectCode);

    boolean existsByName(String name);

    List<Subject> findByPaperId(Long paperId);
}