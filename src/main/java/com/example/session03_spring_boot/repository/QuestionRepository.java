package com.example.session03_spring_boot.repository;

import com.example.session03_spring_boot.model.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question,Long> {
    List<Question>findAllByExam_Id(Long examId);
}
