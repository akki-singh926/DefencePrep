package com.defenceprep.defenceprep_backend.paper.dto.request;

import jakarta.validation.constraints.*;

public class CreatePaperRequest {

    @NotBlank(message = "Paper name is required")
    private String name;

    @NotBlank(message = "Paper code is required")
    private String paperCode;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Duration is required")
    @Min(value = 1)
    private Integer durationInMinutes;

    @NotNull(message = "Total marks is required")
    @Min(value = 1)
    private Integer totalMarks;

    @NotNull(message = "Negative marking is required")
    @DecimalMin(value = "0.0")
    private Double negativeMarking;

    @NotNull(message = "Exam id is required")
    private Long examId;

    public CreatePaperRequest() {
    }

    public String getName() {
        return name;
    }

    public String getPaperCode() {
        return paperCode;
    }

    public String getDescription() {
        return description;
    }

    public Integer getDurationInMinutes() {
        return durationInMinutes;
    }

    public Integer getTotalMarks() {
        return totalMarks;
    }

    public Double getNegativeMarking() {
        return negativeMarking;
    }

    public Long getExamId() {
        return examId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDurationInMinutes(Integer durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }

    public void setTotalMarks(Integer totalMarks) {
        this.totalMarks = totalMarks;
    }

    public void setNegativeMarking(Double negativeMarking) {
        this.negativeMarking = negativeMarking;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }
}