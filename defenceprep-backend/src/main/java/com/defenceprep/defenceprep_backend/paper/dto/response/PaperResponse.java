package com.defenceprep.defenceprep_backend.paper.dto.response;

import java.time.LocalDateTime;

public class PaperResponse {

    private Long id;
    private String name;
    private String paperCode;
    private String description;
    private Integer durationInMinutes;
    private Integer totalMarks;
    private Double negativeMarking;
    private Boolean active;
    private Long examId;
    private String examName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public PaperResponse() {
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getPaperCode() { return paperCode; }
    public String getDescription() { return description; }
    public Integer getDurationInMinutes() { return durationInMinutes; }
    public Integer getTotalMarks() { return totalMarks; }
    public Double getNegativeMarking() { return negativeMarking; }
    public Boolean getActive() { return active; }
    public Long getExamId() { return examId; }
    public String getExamName() { return examName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPaperCode(String paperCode) { this.paperCode = paperCode; }
    public void setDescription(String description) { this.description = description; }
    public void setDurationInMinutes(Integer durationInMinutes) { this.durationInMinutes = durationInMinutes; }
    public void setTotalMarks(Integer totalMarks) { this.totalMarks = totalMarks; }
    public void setNegativeMarking(Double negativeMarking) { this.negativeMarking = negativeMarking; }
    public void setActive(Boolean active) { this.active = active; }
    public void setExamId(Long examId) { this.examId = examId; }
    public void setExamName(String examName) { this.examName = examName; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}