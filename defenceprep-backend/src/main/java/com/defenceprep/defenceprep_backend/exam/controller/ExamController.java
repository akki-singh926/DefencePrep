package com.defenceprep.defenceprep_backend.exam.controller;

import com.defenceprep.defenceprep_backend.common.response.ApiResponse;
import com.defenceprep.defenceprep_backend.exam.dto.request.CreateExamRequest;
import com.defenceprep.defenceprep_backend.exam.dto.response.ExamResponse;
import com.defenceprep.defenceprep_backend.exam.service.ExamService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.defenceprep.defenceprep_backend.exam.dto.request.UpdateExamRequest;
import java.util.List;

@RestController
@RequestMapping("/api/admin/exams")
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ExamResponse>> createExam(
            @Valid @RequestBody CreateExamRequest request) {

        ExamResponse response = examService.createExam(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Exam created successfully",
                        response
                ));
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<ExamResponse>>> getAllExams() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Exams fetched successfully",
                        examService.getAllExams()
                )
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ExamResponse>> getExamById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Exam fetched successfully",
                        examService.getExamById(id)
                )
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ExamResponse>> updateExam(
            @PathVariable Long id,
            @Valid @RequestBody UpdateExamRequest request) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Exam updated successfully",
                        examService.updateExam(id, request)
                )
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteExam(
            @PathVariable Long id) {

        examService.deleteExam(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Exam deleted successfully",
                        null
                )
        );
    }
}