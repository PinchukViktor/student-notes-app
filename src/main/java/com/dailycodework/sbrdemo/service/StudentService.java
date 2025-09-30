package com.dailycodework.sbrdemo.service;

import com.dailycodework.sbrdemo.exception.StudentAlreadyExistsException;
import com.dailycodework.sbrdemo.exception.StudentNotFoundException;
import com.dailycodework.sbrdemo.model.DepartmentStatistics;
import com.dailycodework.sbrdemo.model.Student;
import com.dailycodework.sbrdemo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService implements IStudentService {
    private final StudentRepository studentRepository;

    @Override
    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student addStudent(Student student) {
        if (studentAlreadyExists(student.getEmail())) {
            throw new StudentAlreadyExistsException(student.getEmail() +
                    " already exists!");
        }
        student.calculateScholarship();
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Student student, Long id) {
        return studentRepository.findById(id).map(st -> {
            st.setFirstName(student.getFirstName());
            st.setLastName(student.getLastName());
            st.setEmail(student.getEmail());
            st.setDepartment(student.getDepartment());
            st.setGender(student.getGender());
            st.setEducationLevel(student.getEducationLevel());
            st.setCourseYear(student.getCourseYear());
            st.setAverageGrade(student.getAverageGrade());


            st.calculateScholarship();
            st.setUpdatedAt(LocalDateTime.now());

            return studentRepository.save(st);
        }).orElseThrow(() -> new StudentNotFoundException("Sorry, this student could not be found"));
    }


    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(("Sorry, no student found with the Id : " + id)));
    }

    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException("Sorry, student not found");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public boolean studentAlreadyExists(String email) {
        return studentRepository.findByEmail(email).isPresent();
    }

    public Map<String, DepartmentStatistics> getStudentCountByDepartment() {
        return studentRepository.findAll().stream()
                .collect(Collectors.groupingBy(Student::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                students -> {
                                    long totalCount = students.size();
                                    long regularCount = students.stream()
                                            .filter(student -> "Simple scholarship".equals(student.getScholarshipStatus()))
                                            .count();
                                    long honorsCount = students.stream()
                                            .filter(student -> "Increased scholarship".equals(student.getScholarshipStatus()))
                                            .count();
                                    return new DepartmentStatistics(totalCount, regularCount, honorsCount);
                                }
                        )
                ));
    }




    @Override
    public double getAverageGrade(Long id) {
        Student student = getStudentById(id);
        return student.getAverageGrade();
    }

    @Override
    public String getEducationLevel(Long studentId) {
        Student student = getStudentById(studentId);
        return student.getEducationLevel();
    }
}