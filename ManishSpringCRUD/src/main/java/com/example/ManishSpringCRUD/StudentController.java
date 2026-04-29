package com.example.ManishSpringCRUD;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping(consumes = "application/json", produces = "text/plain")
    public String create(@RequestBody Student s) {
        return service.add(s) > 0 ? "Student Added" : "Failed";
    }

    @GetMapping(produces = "application/json")
    public List<Student> getAll() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable int id) {
        return service.one(id);
    }

    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestBody Student s) {
        return service.edit(id, s) > 0 ? "Updated" : "Failed";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.remove(id) > 0 ? "Deleted" : "Failed";
    }
}