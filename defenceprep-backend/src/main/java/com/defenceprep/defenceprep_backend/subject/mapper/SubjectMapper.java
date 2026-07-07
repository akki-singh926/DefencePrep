package com.defenceprep.defenceprep_backend.subject.mapper;

import com.defenceprep.defenceprep_backend.subject.dto.request.CreateSubjectRequest;
import com.defenceprep.defenceprep_backend.subject.dto.response.SubjectResponse;
import com.defenceprep.defenceprep_backend.subject.entity.Subject;
import org.springframework.stereotype.Component;
import com.defenceprep.defenceprep_backend.subject.dto.request.UpdateSubjectRequest;
@Component
public class SubjectMapper {

    public Subject toEntity(CreateSubjectRequest request) {

        Subject subject = new Subject();

        subject.setName(request.getName());
        subject.setSubjectCode(request.getSubjectCode().toUpperCase());
        subject.setDescription(request.getDescription());
        subject.setActive(true);

        return subject;
    }

    public SubjectResponse toResponse(Subject subject) {

        SubjectResponse response = new SubjectResponse();

        response.setId(subject.getId());
        response.setName(subject.getName());
        response.setSubjectCode(subject.getSubjectCode());
        response.setDescription(subject.getDescription());
        response.setActive(subject.getActive());

        response.setPaperId(subject.getPaper().getId());
        response.setPaperName(subject.getPaper().getName());

        response.setCreatedAt(subject.getCreatedAt());
        response.setUpdatedAt(subject.getUpdatedAt());

        return response;
    }
    public void updateEntity(Subject subject, UpdateSubjectRequest request) {

        subject.setName(request.getName());
        subject.setSubjectCode(request.getSubjectCode().toUpperCase());
        subject.setDescription(request.getDescription());
        subject.setActive(request.getActive());
    }
}