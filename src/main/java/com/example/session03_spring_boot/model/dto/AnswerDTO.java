package com.example.session03_spring_boot.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AnswerDTO {
    private Long id;

    @NotBlank(message = "content can not blank")
    private String content;

    @NotNull
    private Boolean isCorrect;
}
