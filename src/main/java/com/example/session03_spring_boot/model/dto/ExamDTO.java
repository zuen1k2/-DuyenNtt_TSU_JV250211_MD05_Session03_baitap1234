package com.example.session03_spring_boot.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ExamDTO {
    private Long id;

    @NotBlank
    private String title;
    @NotBlank
    private String  description;

}
