package com.example.session03_spring_boot.service;

import com.example.session03_spring_boot.model.dto.QuestionDTO;
import com.example.session03_spring_boot.model.entity.Exam;
import com.example.session03_spring_boot.model.entity.Question;
import com.example.session03_spring_boot.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private ExamService examService;
    public List<Question> getQuestionByExam_Id(Long examId) {
        return questionRepository.findAllByExam_Id(examId);
    }
    public Question saveQuestion (QuestionDTO questionDTO, Long examId) {
        Exam exam = examService.findById(examId);
        Question question = new Question();
        question.setExam(exam);
        question.setContent(questionDTO.getContent());
      return questionRepository.save(question);
    }
    public Question getQuestionById(Long questionId) {
        return questionRepository.findById(questionId).orElse(null);
    }

}
