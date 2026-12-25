package com.sanchez.microservicios_exams.app.exams.services;


import com.sanchez.microservicio_commons.app.commons.models.dto.ExamRequest;
import com.sanchez.microservicio_commons.app.commons.models.dto.ExamResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface ExamService {

    Page<ExamResponse> findAll(Pageable pageable);
    List<ExamResponse> create(List<ExamRequest> requests);
    ExamResponse update(Long id, ExamRequest request);
    ExamResponse get(Long id);
    void delete(Long id);
}
