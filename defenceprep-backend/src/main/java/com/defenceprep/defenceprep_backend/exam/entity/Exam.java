package com.defenceprep.defenceprep_backend.exam.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import com.defenceprep.defenceprep_backend.common.entity.BaseEntity;

@Entity
@Table(name = "exams")
public class Exam extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 20)
    private String examCode;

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


    public Exam() {
    }




    public Long getId() {
        return id;
    }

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



    public void setId(Long id) {
        this.id = id;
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