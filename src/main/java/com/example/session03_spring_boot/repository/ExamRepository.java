package com.example.session03_spring_boot.repository;

import com.example.session03_spring_boot.model.entity.Exam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ExamRepository extends JpaRepository<Exam,Long> {
    @Query("select e from Exam e where (:search is null or e.title like concat('%',:search,'%') )")
    Page<Exam> findAllAndSearch(@Param("search") String search, Pageable pageable);

}
