package com.example.bai4.controller;

import com.example.bai4.model.Student;
import jdk.jfr.ContentType;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class StudentController {
    @GetMapping(value = "/students", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<List<Student>> getStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("1", "student1", 8.5));
        students.add(new Student("2", "student2", 7.5));
        students.add(new Student("3", "student3", 9.0));
        return ResponseEntity.ok(students);
    }
}
