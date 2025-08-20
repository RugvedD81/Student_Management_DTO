package com.sm.Student_Management_DTO.controller;

import com.sm.Student_Management_DTO.dto.StudentRegistrationDTO;
import com.sm.Student_Management_DTO.dto.StudentResponseDTO;
import com.sm.Student_Management_DTO.dto.StudentUpdateDTO;
import com.sm.Student_Management_DTO.entity.Student;
import com.sm.Student_Management_DTO.service.StudentService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAll(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody StudentRegistrationDTO dto){
        studentService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Student Register Successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updatedStudent(@PathVariable Long id, @Valid @RequestBody StudentUpdateDTO updateDTO){

        StudentResponseDTO studentResponseDTO=studentService.updateStudent(id,updateDTO);
        return ResponseEntity.ok(studentResponseDTO);

    }
}
