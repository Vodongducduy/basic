package com.example.controller;

import com.example.domain.Student;
import com.example.dto.SearchQueryRequest;
import com.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/filter")
public class FilterController {

    private final StudentService studentService;

    @Autowired
    public FilterController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/specification")
    public Page<Student> getStudent(@RequestBody SearchQueryRequest request) {
        return studentService.getStudents(request);
    }
}
