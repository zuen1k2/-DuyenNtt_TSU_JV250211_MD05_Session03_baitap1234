package com.example.session03_spring_boot.controller;

import com.example.session03_spring_boot.model.dto.AnswerDTO;
import com.example.session03_spring_boot.model.entity.Answer;
import com.example.session03_spring_boot.model.entity.Question;
import com.example.session03_spring_boot.service.AnswerService;
import com.example.session03_spring_boot.service.QuestionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/answers")
public class AnswerController {
    @Autowired
    private AnswerService answerService;
    @Autowired
    private QuestionService questionService;
    @GetMapping("/questions/{id}")
    public String getAnswers(@PathVariable Long id, Model model){
        Question question = questionService.getQuestionById(id);
        model.addAttribute("question",question);
        model.addAttribute("answers",answerService.getAnswers(id));
        model.addAttribute("answerDTO",new AnswerDTO());
        model.addAttribute("id",id);
        return "questionDetail";
    }
    @PostMapping("/questions/{id}/add")
    public String addAnswer(@Valid @ModelAttribute("answerDTO") AnswerDTO answerDTO, BindingResult bindingResult,@PathVariable Long id,
                            Model model, RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            model.addAttribute("answerDTO",answerDTO);
            return "questionDetail";
        }
        Answer answer = answerService.save(answerDTO,id);
        return   "redirect:/answers/questions/"+id;
    }

}
