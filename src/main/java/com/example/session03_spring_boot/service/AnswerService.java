package com.example.session03_spring_boot.service;

import com.example.session03_spring_boot.model.dto.AnswerDTO;
import com.example.session03_spring_boot.model.entity.Answer;
import com.example.session03_spring_boot.model.entity.Question;
import com.example.session03_spring_boot.repository.AnswerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerService {
    @Autowired
    private AnswerRepository answerRepository;
    @Autowired
    private QuestionService questionService;

    public List<Answer> getAnswers(Long id) {
        return answerRepository.findAllByQuestionId(id);
    }

    public Answer save(AnswerDTO answerDTO, long questionId) {
        Question question = questionService.getQuestionById(questionId);
        Answer answer = new Answer();
        answer.setContent(answerDTO.getContent());
        answer.setIsCorrect(answerDTO.getIsCorrect());
        answer.setQuestion(question);
        return answerRepository.save(answer);
    }

}
