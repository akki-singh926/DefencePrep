package com.defenceprep.defenceprep_backend.exam.dto.request;

import jakarta.validation.constraints.*;

public class UpdateExamRequest {

    @NotBlank(message = "Exam name is required")
    private String name;

    @NotBlank(message = "Exam code is required")
    private String examCode;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Duration is required")
    @Min(1)
    private Integer durationInMinutes;

    @NotNull(message = "Total marks is required")
    @Min(1)
    private Integer totalMarks;

    @NotNull(message = "Negative marking is required")
    @DecimalMin("0.0")
    private Double negativeMarking;

    @NotNull
    private Boolean active;

    public UpdateExamRequest() {}

    public String getName() {
        return name;
    }

    public String getExamCode() {
        return examCode;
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

    public Boolean getActive() {
        return active;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExamCode(String examCode) {
        this.examCode = examCode;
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

    public void setActive(Boolean active) {
        this.active = active;
    }
}