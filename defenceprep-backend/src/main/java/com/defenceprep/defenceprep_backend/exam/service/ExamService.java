package com.defenceprep.defenceprep_backend.exam.service;

import com.defenceprep.defenceprep_backend.exam.dto.request.CreateExamRequest;
import com.defenceprep.defenceprep_backend.exam.dto.request.UpdateExamRequest;
import com.defenceprep.defenceprep_backend.exam.dto.response.ExamResponse;

import java.util.List;

public interface ExamService {

    ExamResponse createExam(CreateExamRequest request);

    List<ExamResponse> getAllExams();

    ExamResponse getExamById(Long id);

    ExamResponse updateExam(Long id, UpdateExamRequest request);

    void deleteExam(Long id);
}