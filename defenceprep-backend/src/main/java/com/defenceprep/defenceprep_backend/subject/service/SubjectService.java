package com.defenceprep.defenceprep_backend.subject.service;

import com.defenceprep.defenceprep_backend.subject.dto.request.CreateSubjectRequest;
import com.defenceprep.defenceprep_backend.subject.dto.response.SubjectResponse;
import com.defenceprep.defenceprep_backend.subject.dto.request.UpdateSubjectRequest;
import java.util.List;

public interface SubjectService {

    SubjectResponse createSubject(CreateSubjectRequest request);

    List<SubjectResponse> getAllSubjects();

    List<SubjectResponse> getSubjectsByPaper(Long paperId);

    SubjectResponse getSubjectById(Long id);
    SubjectResponse updateSubject(Long id, UpdateSubjectRequest request);
    void deleteSubject(Long id);
}