package com.defenceprep.defenceprep_backend.paper.service;

import com.defenceprep.defenceprep_backend.paper.dto.request.CreatePaperRequest;
import com.defenceprep.defenceprep_backend.paper.dto.response.PaperResponse;

import java.util.List;

public interface PaperService {

    PaperResponse createPaper(CreatePaperRequest request);

    List<PaperResponse> getAllPapers();

    List<PaperResponse> getPapersByExam(Long examId);

    PaperResponse getPaperById(Long id);

    void deletePaper(Long id);
}