package com.defenceprep.defenceprep_backend.exam.service.impl;

import com.defenceprep.defenceprep_backend.common.exception.ResourceAlreadyExistsException;
import com.defenceprep.defenceprep_backend.common.exception.ResourceNotFoundException;
import com.defenceprep.defenceprep_backend.exam.dto.request.CreateExamRequest;
import com.defenceprep.defenceprep_backend.exam.dto.request.UpdateExamRequest;
import com.defenceprep.defenceprep_backend.exam.dto.response.ExamResponse;
import com.defenceprep.defenceprep_backend.exam.entity.Exam;
import com.defenceprep.defenceprep_backend.exam.mapper.ExamMapper;
import com.defenceprep.defenceprep_backend.exam.repository.ExamRepository;
import com.defenceprep.defenceprep_backend.exam.service.ExamService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final ExamMapper examMapper;

    public ExamServiceImpl(ExamRepository examRepository,
                           ExamMapper examMapper) {
        this.examRepository = examRepository;
        this.examMapper = examMapper;
    }

    @Override
    public ExamResponse createExam(CreateExamRequest request) {

        if (examRepository.existsByName(request.getName())) {
            throw new ResourceAlreadyExistsException("Exam name already exists.");
        }

        if (examRepository.existsByExamCode(request.getExamCode().toUpperCase())) {
            throw new ResourceAlreadyExistsException("Exam code already exists.");
        }

        Exam exam = examMapper.toEntity(request);

        Exam savedExam = examRepository.save(exam);

        return examMapper.toResponse(savedExam);
    }

    @Override
    public List<ExamResponse> getAllExams() {

        return examRepository.findAll()
                .stream()
                .map(examMapper::toResponse)
                .toList();
    }

    @Override
    public ExamResponse getExamById(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Exam not found with id : " + id));

        return examMapper.toResponse(exam);
    }

    @Override
    public ExamResponse updateExam(Long id, UpdateExamRequest request) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Exam not found with id : " + id));

        examMapper.updateEntity(exam, request);

        Exam updatedExam = examRepository.save(exam);

        return examMapper.toResponse(updatedExam);
    }

    @Override
    public void deleteExam(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Exam not found with id : " + id));

        examRepository.delete(exam);
    }
}