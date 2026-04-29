package com.example.ManishSpringCRUD;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbc;

    public StudentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Student> mapper = (rs, i) -> new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course"));

    public int insert(Student s) {
        return jdbc.update(
                "INSERT INTO student(name,email,course) VALUES (?,?,?)",
                s.getName(), s.getEmail(), s.getCourse());
    }

    public List<Student> findAll() {
        return jdbc.query("SELECT id,name,email,course FROM student", mapper);
    }

    public Student findById(int id) {
        return jdbc.queryForObject(
                "SELECT id,name,email,course FROM student WHERE id=?",
                mapper,
                id);
    }

    public int update(int id, Student s) {
        return jdbc.update(
                "UPDATE student SET name=?,email=?,course=? WHERE id=?",
                s.getName(), s.getEmail(), s.getCourse(), id);
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM student WHERE id=?", id);
    }
}