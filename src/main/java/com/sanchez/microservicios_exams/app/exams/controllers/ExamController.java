package com.sanchez.microservicios_exams.app.exams.controllers;

import com.sanchez.microservicios_exams.app.exams.models.dto.ExamRequest;
import com.sanchez.microservicios_exams.app.exams.models.dto.ExamResponse;
import com.sanchez.microservicios_exams.app.exams.services.ExamService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import jakarta.ws.rs.Path;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @GetMapping
    public ResponseEntity<Page<ExamResponse>> getAllExams(@PageableDefault(size = 3, sort = "id")Pageable pageable){
        return ResponseEntity.ok().body(examService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExamResponse> findByIdExam(@PathVariable Long id){
        return ResponseEntity.ok(examService.get(id));
    }

    @PostMapping
    public ResponseEntity<List<ExamResponse>> createAllExams(
            @RequestBody
            @NotEmpty
            @Size(max = 100, message = "The list must contain between 1 and 100 exams")
            List<@Valid ExamRequest> requests){

        List<ExamResponse> created = examService.create(requests);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);

    }
    @PutMapping("/{id}")
    public ResponseEntity<ExamResponse> updateExam(@PathVariable Long id, @Valid @RequestBody ExamRequest request){
        return ResponseEntity.ok(examService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExam(@PathVariable Long id){

        examService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
