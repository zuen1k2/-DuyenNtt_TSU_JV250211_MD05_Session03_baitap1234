package com.example.session03_spring_boot.controller;

import com.example.session03_spring_boot.model.dto.ExamDTO;
import com.example.session03_spring_boot.model.entity.Exam;
import com.example.session03_spring_boot.service.ExamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/exams")
public class ExamController {
    @Autowired
    private ExamService examService;
    @GetMapping
    public String listExams(@RequestParam(name = "page", defaultValue = "0") int page,
                            Model model, @RequestParam(name = "size",defaultValue = "5") int size){
        Page<Exam> examPage = examService.findAll(PageRequest.of(page,size),"");
        List<Integer> pages = new ArrayList<>();
        for (int i = 1; i <= examPage.getTotalPages(); i++ ) {
            pages.add(i);
        }
        model.addAttribute("pages",pages);
        model.addAttribute("page",page);
        model.addAttribute("exams",examPage.getContent());
        model.addAttribute("exam",new ExamDTO());
        return "examList";
    }

    @PostMapping("/add")
    public String addExam(@Valid @ModelAttribute("exam") ExamDTO examDTO, BindingResult bindingResult,
                          RedirectAttributes redirectAttributes){
        if(bindingResult.hasErrors()){
            redirectAttributes.addFlashAttribute("exam",examDTO);
            return "examList";
        }
        Exam exam = examService.save(examDTO);
        if (exam != null) {
            redirectAttributes.addFlashAttribute("message","Exam has been saved successfully");
        }else {
            redirectAttributes.addFlashAttribute("exam",examDTO);
            redirectAttributes.addFlashAttribute("message","Failed to save the exam");
        }
        return "redirect:/exams";
    }
}
