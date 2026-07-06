package com.defenceprep.defenceprep_backend.paper.service.impl;

import com.defenceprep.defenceprep_backend.common.exception.ResourceAlreadyExistsException;
import com.defenceprep.defenceprep_backend.common.exception.ResourceNotFoundException;
import com.defenceprep.defenceprep_backend.exam.entity.Exam;
import com.defenceprep.defenceprep_backend.exam.repository.ExamRepository;
import com.defenceprep.defenceprep_backend.paper.dto.request.CreatePaperRequest;
import com.defenceprep.defenceprep_backend.paper.dto.response.PaperResponse;
import com.defenceprep.defenceprep_backend.paper.entity.Paper;
import com.defenceprep.defenceprep_backend.paper.mapper.PaperMapper;
import com.defenceprep.defenceprep_backend.paper.repository.PaperRepository;
import com.defenceprep.defenceprep_backend.paper.service.PaperService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaperServiceImpl implements PaperService {

    private final PaperRepository paperRepository;
    private final ExamRepository examRepository;
    private final PaperMapper paperMapper;

    public PaperServiceImpl(PaperRepository paperRepository,
                            ExamRepository examRepository,
                            PaperMapper paperMapper) {

        this.paperRepository = paperRepository;
        this.examRepository = examRepository;
        this.paperMapper = paperMapper;
    }

    @Override
    public PaperResponse createPaper(CreatePaperRequest request) {

        if (paperRepository.existsByPaperCode(request.getPaperCode().toUpperCase())) {
            throw new ResourceAlreadyExistsException("Paper code already exists.");
        }

        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Exam not found."));

        Paper paper = paperMapper.toEntity(request);

        paper.setExam(exam);

        Paper savedPaper = paperRepository.save(paper);

        return paperMapper.toResponse(savedPaper);
    }

    @Override
    public List<PaperResponse> getAllPapers() {

        return paperRepository.findAll()
                .stream()
                .map(paperMapper::toResponse)
                .toList();
    }

    @Override
    public List<PaperResponse> getPapersByExam(Long examId) {

        return paperRepository.findByExamId(examId)
                .stream()
                .map(paperMapper::toResponse)
                .toList();
    }

    @Override
    public PaperResponse getPaperById(Long id) {

        Paper paper = paperRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Paper not found."));

        return paperMapper.toResponse(paper);
    }

    @Override
    public void deletePaper(Long id) {

        Paper paper = paperRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Paper not found."));

        paperRepository.delete(paper);
    }
}