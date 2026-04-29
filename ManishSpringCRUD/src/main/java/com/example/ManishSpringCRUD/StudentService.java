package com.example.ManishSpringCRUD;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public int add(Student s) {
        return repo.insert(s);
    }

    public List<Student> all() {
        return repo.findAll();
    }

    public Student one(int id) {
        return repo.findById(id);
    }

    public int edit(int id, Student s) {
        return repo.update(id, s);
    }

    public int remove(int id) {
        return repo.delete(id);
    }
}