package com.example.student_management_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student_management_system.entity.Student;
import com.example.student_management_system.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Student updateStudent(Long id, Student student) {

        Student old = repository.findById(id).orElse(null);

        if (old != null) {

            old.setName(student.getName());
            old.setEmail(student.getEmail());
            old.setCourse(student.getCourse());
            old.setAge(student.getAge());

            return repository.save(old);
        }

        return null;
    }

    @Override
    public void deleteStudent(Long id) {

        repository.deleteById(id);

    }

}