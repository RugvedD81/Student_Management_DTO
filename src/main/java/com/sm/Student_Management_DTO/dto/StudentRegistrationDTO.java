package com.sm.Student_Management_DTO.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentRegistrationDTO {

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String course;
}
