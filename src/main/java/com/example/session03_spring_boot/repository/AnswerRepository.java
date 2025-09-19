package com.example.session03_spring_boot.repository;

import com.example.session03_spring_boot.model.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer,Long> {
    @Query("select a from Answer a where a.question.id =:id")
    List<Answer> findAllByQuestionId(@Param("id") Long id);
}
