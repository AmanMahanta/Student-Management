package com.StudentManagement.service;

import com.StudentManagement.entity.Student;
import com.StudentManagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> getAllStudents(){
        return repository.findAll();
    }
    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public Student addStudent(Student student){
        return repository.save(student);
    }
    public Student updateStudent(Long id ,Student updated){
        Student existing = repository.findById(id).orElse(null);
        if(existing != null){
            existing.setName(updated.getName());
            existing.setEmail(updated.getEmail());
            existing.setCourse(updated.getCourse());
            existing.setAge(updated.getAge());
            return repository.save(existing);
        }
        return null;
    }
    public String deleteStudent(Long id){
        repository.deleteById(id);
        return "Student deleted by id: " + id;
    }
}
