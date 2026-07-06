package com.defenceprep.defenceprep_backend.paper.entity;

import com.defenceprep.defenceprep_backend.common.entity.BaseEntity;
import com.defenceprep.defenceprep_backend.exam.entity.Exam;
import jakarta.persistence.*;

@Entity
@Table(name = "papers")
public class Paper extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String paperCode;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Integer durationInMinutes;

    @Column(nullable = false)
    private Integer totalMarks;

    @Column(nullable = false)
    private Double negativeMarking;

    @Column(nullable = false)
    private Boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    public Paper() {
    }

    public Long getId() {
        return id;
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

    public Boolean getActive() {
        return active;
    }

    public Exam getExam() {
        return exam;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }
}