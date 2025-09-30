package com.dailycodework.sbrdemo.controller;

import com.dailycodework.sbrdemo.model.DepartmentStatistics;
import com.dailycodework.sbrdemo.model.Student;
import com.dailycodework.sbrdemo.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin("http://localhost:3000")
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final IStudentService studentService;

    @GetMapping
    public ResponseEntity<List<Student>> getStudents() {
        return new ResponseEntity<>(studentService.getStudents(), HttpStatus.FOUND);
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        validateCourseYear(student);
        validateAverageGrade(student.getAverageGrade());
        student.calculateScholarship();
        return studentService.addStudent(student);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(@RequestBody Student student, @PathVariable Long id) {
        validateCourseYear(student);
        validateAverageGrade(student.getAverageGrade());
        student.calculateScholarship();
        return studentService.updateStudent(student, id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }


    private void validateAverageGrade(double grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Average grade must be between 0 and 100");
        }
    }

    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/check-email")
    public ResponseEntity<Boolean> checkEmailExists(@RequestParam String email) {
        boolean exists = studentService.studentAlreadyExists(email);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/stats")
    public Map<String, DepartmentStatistics> getStudentStatistics() {
        return studentService.getStudentCountByDepartment();
    }

    @GetMapping("/average-grade/{id}")
    public ResponseEntity<Double> getAverageGrade(@PathVariable Long id) {
        double averageGrade = studentService.getAverageGrade(id);
        return ResponseEntity.ok(averageGrade);
    }

    @GetMapping("/education-level/{id}")
    public ResponseEntity<String> getEducationLevel(@PathVariable Long id) {
        String educationLevel = studentService.getEducationLevel(id);
        return ResponseEntity.ok(educationLevel);
    }


    private void validateCourseYear(Student student) {
        if (student.getEducationLevel().equalsIgnoreCase("Bachelor")) {
            if (student.getCourseYear() < 1 || student.getCourseYear() > 4) {
                throw new IllegalArgumentException("Invalid course year for Bachelor.");
            }
        } else if (student.getEducationLevel().equalsIgnoreCase("Master")) {
            if (student.getCourseYear() < 1 || student.getCourseYear() > 2) {
                throw new IllegalArgumentException("Invalid course year for Master.");
            }
        }
    }
}