package com.sanchez.microservicios_exams.app.exams.services;

import com.sanchez.microservicios_exams.app.exams.exceptions.DuplicateResourceException;
import com.sanchez.microservicios_exams.app.exams.exceptions.ExamNotFoundException;
import com.sanchez.microservicios_exams.app.exams.models.dto.ExamRequest;
import com.sanchez.microservicios_exams.app.exams.models.dto.ExamResponse;
import com.sanchez.microservicios_exams.app.exams.models.entity.Exam;
import com.sanchez.microservicios_exams.app.exams.models.entity.Question;
import com.sanchez.microservicios_exams.app.exams.models.mappers.MapperExam;
import com.sanchez.microservicios_exams.app.exams.repositories.ExamRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;

    public ExamServiceImpl(ExamRepository examRepository) {
        this.examRepository = examRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ExamResponse> findAll(Pageable pageable) {
        return examRepository.findAll(pageable)
                .map(MapperExam::toResponse);
    }

    @Override
    @Transactional
    public List<ExamResponse> create(List<ExamRequest> request) {
        // 1. Get names, in the same order as the list
        Set<String> names = request.stream()
                .map(r -> r.name().trim().toLowerCase())
                .collect(Collectors.toSet());
        // 2. Duplicates within the list itself
        Set<String> seen = new HashSet<>();
        Set<String> repeatedInRequest = names
                                        .stream()
                                        .filter(n -> !seen.add(n))
                                        .collect(Collectors.toCollection(LinkedHashSet::new));
        if (!repeatedInRequest.isEmpty()) {
            throw new DuplicateResourceException(
                    "Repeated names in the application: " + String.join(", ", repeatedInRequest));
        }
        // 3. Duplicates against the database (a single query)
        List<String> existing = examRepository.findExistingNames(names);
        if (!existing.isEmpty()) {
            throw new DuplicateResourceException(
                    "There are already exams with the name exams: " + String.join(", ", existing));
        }

        // 4. Save all
        List<Exam> entities = request.stream()
                .map(MapperExam::toEntity)
                .toList();




        return examRepository.saveAll(entities)
                .stream()
                .map(MapperExam::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ExamResponse update(Long id, ExamRequest request) {

        Exam examUpdate = getExam(id);

        if (examRepository.existsByNameAndIdNot(request.name(), id)) {
            throw new DuplicateResourceException(request.name());
        }

        examUpdate.setName(request.name());

        examUpdate.getQuestions()
                .stream()
                .filter(question -> !request.questions().contains(question))
                .forEach(examUpdate::removeQuestion);

        examUpdate.setQuestions(request.questions());

        return MapperExam.toResponse(examRepository.save(examUpdate));
    }

    @Override
    @Transactional(readOnly = true)
    public ExamResponse get(Long id) {

        return examRepository.findById(id)
                .map(MapperExam::toResponse)
                .orElseThrow(() -> new ExamNotFoundException(id));
    }

    @Override
    @Transactional
    public void delete(Long id) {

        examRepository.delete(getExam(id));


    }

    private Exam getExam(Long id){
        return examRepository.findById(id)
                .orElseThrow(() -> new ExamNotFoundException(id));
    }
}
