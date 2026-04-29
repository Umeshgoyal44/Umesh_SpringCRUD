package com.practice.edumanage.service;

import com.practice.edumanage.model.Student;
import com.practice.edumanage.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public String createStudent(Student student) {
        int result = studentRepository.save(student);
        if (result > 0) {
            return "Student created successfully";
        }
        return "Failed to create student";
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
        return studentRepository.findById(id).orElse(null);
    }

    public String updateStudent(Integer id, Student student) {
        int result = studentRepository.update(id, student);
        if (result > 0) {
            return "Student updated successfully";
        }
        return "Failed to update student or student not found";
    }

    public String deleteStudent(Integer id) {
        int result = studentRepository.deleteById(id);
        if (result > 0) {
            return "Student deleted successfully";
        }
        return "Failed to delete student or student not found";
    }
}
