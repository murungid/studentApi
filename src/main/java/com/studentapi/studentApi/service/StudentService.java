package com.studentapi.studentApi.service;

import com.studentapi.studentApi.dto.StudentRequestDTO;
import com.studentapi.studentApi.dto.StudentResponseDTO;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {
    StudentResponseDTO createStudent(StudentRequestDTO dto);
    List<StudentResponseDTO> getAllStudents();
    StudentResponseDTO getStudentById(Long id);
    StudentResponseDTO updateStudent(Long id,StudentRequestDTO dto);
    void deleteStudent(Long id);
}
