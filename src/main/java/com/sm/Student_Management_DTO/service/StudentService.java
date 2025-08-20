package com.sm.Student_Management_DTO.service;

import com.sm.Student_Management_DTO.dto.StudentRegistrationDTO;
import com.sm.Student_Management_DTO.dto.StudentResponseDTO;
import com.sm.Student_Management_DTO.dto.StudentUpdateDTO;
import com.sm.Student_Management_DTO.entity.Student;
import com.sm.Student_Management_DTO.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;


    public void register(StudentRegistrationDTO dto){
        Student student=new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());

        studentRepository.save(student);
    }

    public List<StudentResponseDTO> getAllStudents(){
        return studentRepository.findAll()
                .stream()
                .map(student -> new StudentResponseDTO(student.getName(),student.getCourse()))
                .collect(Collectors.toList());
    }

    public StudentResponseDTO updateStudent(Long id, StudentUpdateDTO updateDTO){
        Student student=studentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Student not found with id "+id));

        student.setCourse(student.getCourse());
        student.setAddress(student.getAddress());

        Student updated= studentRepository.save(student);

        return new StudentResponseDTO(updated.getCourse(), updated.getAddress());
    }
}
