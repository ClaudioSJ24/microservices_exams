package com.sanchez.microservicios_exams.app.exams.repositories;


import com.sanchez.microservicio_commons.app.commons.models.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    @Query("SELECT s.name FROM Exam s WHERE s.name IN :names")
    List<String> findExistingNames(@Param("names") Collection<String> names);
    boolean existsByNameAndIdNot(String name, Long id);
}
