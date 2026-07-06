package com.defenceprep.defenceprep_backend.paper.repository;

import com.defenceprep.defenceprep_backend.paper.entity.Paper;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaperRepository extends JpaRepository<Paper, Long> {

    Optional<Paper> findByPaperCode(String paperCode);

    boolean existsByPaperCode(String paperCode);

    boolean existsByName(String name);

    List<Paper> findByExamId(Long examId);
}