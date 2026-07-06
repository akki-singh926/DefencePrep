package com.defenceprep.defenceprep_backend.paper.mapper;

import com.defenceprep.defenceprep_backend.paper.dto.request.CreatePaperRequest;
import com.defenceprep.defenceprep_backend.paper.dto.response.PaperResponse;
import com.defenceprep.defenceprep_backend.paper.entity.Paper;
import org.springframework.stereotype.Component;

@Component
public class PaperMapper {

    public Paper toEntity(CreatePaperRequest request) {

        Paper paper = new Paper();

        paper.setName(request.getName());
        paper.setPaperCode(request.getPaperCode().toUpperCase());
        paper.setDescription(request.getDescription());
        paper.setDurationInMinutes(request.getDurationInMinutes());
        paper.setTotalMarks(request.getTotalMarks());
        paper.setNegativeMarking(request.getNegativeMarking());
        paper.setActive(true);

        return paper;
    }

    public PaperResponse toResponse(Paper paper) {

        PaperResponse response = new PaperResponse();

        response.setId(paper.getId());
        response.setName(paper.getName());
        response.setPaperCode(paper.getPaperCode());
        response.setDescription(paper.getDescription());
        response.setDurationInMinutes(paper.getDurationInMinutes());
        response.setTotalMarks(paper.getTotalMarks());
        response.setNegativeMarking(paper.getNegativeMarking());
        response.setActive(paper.getActive());

        response.setExamId(paper.getExam().getId());
        response.setExamName(paper.getExam().getName());

        response.setCreatedAt(paper.getCreatedAt());
        response.setUpdatedAt(paper.getUpdatedAt());

        return response;
    }
}