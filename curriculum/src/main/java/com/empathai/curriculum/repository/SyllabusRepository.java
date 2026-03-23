package com.empathai.curriculum.repository;

import com.empathai.curriculum.entity.Syllabus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SyllabusRepository extends JpaRepository<Syllabus, Long> {
    List<Syllabus> findAllByOrderByIdAsc();
    List<Syllabus> findByClassLevel(String classLevel);
}