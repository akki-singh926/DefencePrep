package com.defenceprep.defenceprep_backend.subject.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateSubjectRequest {

    @NotBlank(message = "Subject name is required")
    private String name;

    @NotBlank(message = "Subject code is required")
    private String subjectCode;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Paper id is required")
    private Long paperId;

    public CreateSubjectRequest() {
    }

    public String getName() {
        return name;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getDescription() {
        return description;
    }

    public Long getPaperId() {
        return paperId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPaperId(Long paperId) {
        this.paperId = paperId;
    }
}