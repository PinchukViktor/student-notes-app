package com.dailycodework.sbrdemo.service;

import com.dailycodework.sbrdemo.model.DepartmentStatistics;
import com.dailycodework.sbrdemo.model.Student;

import java.util.List;
import java.util.Map;

public interface IStudentService {

    Student addStudent(Student student);

    List<Student> getStudents();

    Student updateStudent(Student student, Long id);

    Student getStudentById(Long id);

    void deleteStudent(Long id);

    boolean studentAlreadyExists(String email);

    Map<String, DepartmentStatistics> getStudentCountByDepartment();

    double getAverageGrade(Long studentId);// Повертаємо середній бал

    String getEducationLevel(Long studentId);
}