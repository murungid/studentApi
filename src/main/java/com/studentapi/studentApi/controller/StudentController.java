package com.studentapi.studentApi.controller;

import com.studentapi.studentApi.dto.StudentRequestDTO;
import com.studentapi.studentApi.dto.StudentResponseDTO;
import com.studentapi.studentApi.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController (StudentService studentService){
        this.studentService= studentService;
    }
    @PostMapping
    public StudentResponseDTO create(@Valid @RequestBody StudentRequestDTO dto) {
        return studentService.createStudent(dto);
    }

    @GetMapping
    public List<StudentResponseDTO> getAll(){
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponseDTO getById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentResponseDTO update(@PathVariable Long id,
                                    @Valid @RequestBody StudentRequestDTO dto){
        return studentService.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        studentService.deleteStudent(id);
    }

}
