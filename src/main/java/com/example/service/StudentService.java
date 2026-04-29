package com.example.service;

import com.example.domain.Student;
import com.example.dto.SearchQueryRequest;
import com.example.repository.SearchExecutor;
import com.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final SearchExecutor searchExecutor;

    @Autowired
    public StudentService(StudentRepository studentRepository, SearchExecutor searchExecutor) {
        this.studentRepository = studentRepository;
        this.searchExecutor = searchExecutor;
    }

    public Page<Student> getStudents(SearchQueryRequest request) {
        // Generic execution using the centralized SearchExecutor
        return searchExecutor.execute(studentRepository, request);
    }
}
