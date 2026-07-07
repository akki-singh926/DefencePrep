package com.defenceprep.defenceprep_backend.subject.controller;

import com.defenceprep.defenceprep_backend.common.response.ApiResponse;
import com.defenceprep.defenceprep_backend.subject.dto.request.CreateSubjectRequest;
import com.defenceprep.defenceprep_backend.subject.dto.request.UpdateSubjectRequest;
import com.defenceprep.defenceprep_backend.subject.dto.response.SubjectResponse;
import com.defenceprep.defenceprep_backend.subject.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SubjectResponse>> createSubject(
            @Valid @RequestBody CreateSubjectRequest request) {

        SubjectResponse response = subjectService.createSubject(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Subject created successfully",
                        response
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SubjectResponse>>> getAllSubjects() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Subjects fetched successfully",
                        subjectService.getAllSubjects()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SubjectResponse>> getSubjectById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Subject fetched successfully",
                        subjectService.getSubjectById(id)
                )
        );
    }

    @GetMapping("/paper/{paperId}")
    public ResponseEntity<ApiResponse<List<SubjectResponse>>> getSubjectsByPaper(
            @PathVariable Long paperId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Subjects fetched successfully",
                        subjectService.getSubjectsByPaper(paperId)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteSubject(
            @PathVariable Long id) {

        subjectService.deleteSubject(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Subject deleted successfully",
                        null
                )
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SubjectResponse>> updateSubject(
            @PathVariable Long id,
            @Valid @RequestBody UpdateSubjectRequest request) {

        SubjectResponse response =
                subjectService.updateSubject(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Subject updated successfully",
                        response
                )
        );
    }
}