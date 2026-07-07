package com.defenceprep.defenceprep_backend.subject.dto.response;

import java.time.LocalDateTime;

public class SubjectResponse {

    private Long id;
    private String name;
    private String subjectCode;
    private String description;
    private Boolean active;

    private Long paperId;
    private String paperName;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public SubjectResponse() {
    }

    public Long getId() {
        return id;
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

    public Boolean getActive() {
        return active;
    }

    public Long getPaperId() {
        return paperId;
    }

    public String getPaperName() {
        return paperName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setPaperId(Long paperId) {
        this.paperId = paperId;
    }

    public void setPaperName(String paperName) {
        this.paperName = paperName;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}