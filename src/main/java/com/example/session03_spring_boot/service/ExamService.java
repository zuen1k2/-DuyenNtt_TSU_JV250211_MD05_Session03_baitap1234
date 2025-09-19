package com.example.session03_spring_boot.service;

import com.example.session03_spring_boot.model.dto.ExamDTO;
import com.example.session03_spring_boot.model.entity.Exam;
import com.example.session03_spring_boot.repository.ExamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ExamService {
    @Autowired
    private ExamRepository examRepository;

    public Page<Exam> findAll(Pageable pageable,String search){
        return examRepository.findAllAndSearch(search, pageable);
    }
    public Exam save(ExamDTO examDTO){
        Exam exam = new Exam();
        exam.setTitle(examDTO.getTitle());
        exam.setDescription(examDTO.getDescription());
        return examRepository.save(exam);
    }
    public Exam findById(Long id){
        return examRepository.findById(id).orElse(null);

    }

}
