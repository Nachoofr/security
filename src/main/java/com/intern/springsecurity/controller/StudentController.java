package com.intern.springsecurity.controller;

import com.intern.springsecurity.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>(){
        {
            add(new Student(1, "Alice", "A"));
            add(new Student(2, "Bob", "B"));
            add(new Student(3, "Charlie", "C"));
        }
    };


    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    @GetMapping("/csrf-token")
    public CsrfToken getToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");

    }
    @PostMapping("/students" )
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }
}
