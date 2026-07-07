package com.defenceprep.defenceprep_backend.subject.service.impl;

import com.defenceprep.defenceprep_backend.common.exception.ResourceAlreadyExistsException;
import com.defenceprep.defenceprep_backend.common.exception.ResourceNotFoundException;
import com.defenceprep.defenceprep_backend.paper.entity.Paper;
import com.defenceprep.defenceprep_backend.paper.repository.PaperRepository;
import com.defenceprep.defenceprep_backend.subject.dto.request.CreateSubjectRequest;
import com.defenceprep.defenceprep_backend.subject.dto.response.SubjectResponse;
import com.defenceprep.defenceprep_backend.subject.entity.Subject;
import com.defenceprep.defenceprep_backend.subject.mapper.SubjectMapper;
import com.defenceprep.defenceprep_backend.subject.repository.SubjectRepository;
import com.defenceprep.defenceprep_backend.subject.service.SubjectService;
import org.springframework.stereotype.Service;
import com.defenceprep.defenceprep_backend.subject.dto.request.UpdateSubjectRequest;
import java.util.List;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;
    private final PaperRepository paperRepository;
    private final SubjectMapper subjectMapper;

    public SubjectServiceImpl(SubjectRepository subjectRepository,
                              PaperRepository paperRepository,
                              SubjectMapper subjectMapper) {

        this.subjectRepository = subjectRepository;
        this.paperRepository = paperRepository;
        this.subjectMapper = subjectMapper;
    }

    @Override
    public SubjectResponse createSubject(CreateSubjectRequest request) {

        if (subjectRepository.existsBySubjectCode(request.getSubjectCode().toUpperCase())) {
            throw new ResourceAlreadyExistsException("Subject code already exists.");
        }

        Paper paper = paperRepository.findById(request.getPaperId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Paper not found."));

        Subject subject = subjectMapper.toEntity(request);

        subject.setPaper(paper);

        Subject savedSubject = subjectRepository.save(subject);

        return subjectMapper.toResponse(savedSubject);
    }

    @Override
    public List<SubjectResponse> getAllSubjects() {

        return subjectRepository.findAll()
                .stream()
                .map(subjectMapper::toResponse)
                .toList();
    }

    @Override
    public List<SubjectResponse> getSubjectsByPaper(Long paperId) {

        return subjectRepository.findByPaperId(paperId)
                .stream()
                .map(subjectMapper::toResponse)
                .toList();
    }

    @Override
    public SubjectResponse getSubjectById(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found."));

        return subjectMapper.toResponse(subject);
    }

    @Override
    public void deleteSubject(Long id) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found."));

        subjectRepository.delete(subject);
    }
    @Override
    public SubjectResponse updateSubject(Long id,
                                         UpdateSubjectRequest request) {

        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subject not found."));

        Paper paper = paperRepository.findById(request.getPaperId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Paper not found."));

        subjectMapper.updateEntity(subject, request);

        subject.setPaper(paper);

        Subject updatedSubject = subjectRepository.save(subject);

        return subjectMapper.toResponse(updatedSubject);
    }
}