package com.defenceprep.defenceprep_backend.paper.controller;

import com.defenceprep.defenceprep_backend.common.response.ApiResponse;
import com.defenceprep.defenceprep_backend.paper.dto.request.CreatePaperRequest;
import com.defenceprep.defenceprep_backend.paper.dto.response.PaperResponse;
import com.defenceprep.defenceprep_backend.paper.service.PaperService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/papers")
public class PaperController {

    private final PaperService paperService;

    public PaperController(PaperService paperService) {
        this.paperService = paperService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PaperResponse>> createPaper(
            @Valid @RequestBody CreatePaperRequest request) {

        PaperResponse response = paperService.createPaper(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Paper created successfully",
                        response
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PaperResponse>>> getAllPapers() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Papers fetched successfully",
                        paperService.getAllPapers()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaperResponse>> getPaperById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Paper fetched successfully",
                        paperService.getPaperById(id)
                )
        );
    }

    @GetMapping("/exam/{examId}")
    public ResponseEntity<ApiResponse<List<PaperResponse>>> getPapersByExam(
            @PathVariable Long examId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Papers fetched successfully",
                        paperService.getPapersByExam(examId)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deletePaper(
            @PathVariable Long id) {

        paperService.deletePaper(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Paper deleted successfully",
                        null
                )
        );
    }
}