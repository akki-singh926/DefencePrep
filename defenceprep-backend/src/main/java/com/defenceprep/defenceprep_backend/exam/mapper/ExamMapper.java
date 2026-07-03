package com.defenceprep.defenceprep_backend.exam.mapper;

import com.defenceprep.defenceprep_backend.exam.dto.request.CreateExamRequest;
import com.defenceprep.defenceprep_backend.exam.dto.response.ExamResponse;
import com.defenceprep.defenceprep_backend.exam.entity.Exam;
import org.springframework.stereotype.Component;
import com.defenceprep.defenceprep_backend.exam.dto.request.UpdateExamRequest;
@Component
public class ExamMapper {

    public Exam toEntity(CreateExamRequest request) {

        Exam exam = new Exam();

        exam.setName(request.getName());
        exam.setExamCode(request.getExamCode().toUpperCase());
        exam.setDescription(request.getDescription());
        exam.setDurationInMinutes(request.getDurationInMinutes());
        exam.setTotalMarks(request.getTotalMarks());
        exam.setNegativeMarking(request.getNegativeMarking());
        exam.setActive(true);

        return exam;
    }

    public ExamResponse toResponse(Exam exam) {

        ExamResponse response = new ExamResponse();

        response.setId(exam.getId());
        response.setName(exam.getName());
        response.setExamCode(exam.getExamCode());
        response.setDescription(exam.getDescription());
        response.setDurationInMinutes(exam.getDurationInMinutes());
        response.setTotalMarks(exam.getTotalMarks());
        response.setNegativeMarking(exam.getNegativeMarking());
        response.setActive(exam.getActive());
        response.setCreatedAt(exam.getCreatedAt());
        response.setUpdatedAt(exam.getUpdatedAt());

        return response;
    }
    public void updateEntity(Exam exam,
                             UpdateExamRequest request) {

        exam.setName(request.getName());
        exam.setExamCode(request.getExamCode().toUpperCase());
        exam.setDescription(request.getDescription());
        exam.setDurationInMinutes(request.getDurationInMinutes());
        exam.setTotalMarks(request.getTotalMarks());
        exam.setNegativeMarking(request.getNegativeMarking());
        exam.setActive(request.getActive());
    }
}