package com.example.lyn_order;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StaffController {

    private final JdbcTemplate jdbc;

    public StaffController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/staff")
    public List<Map<String, Object>> staff() {
        return jdbc.queryForList("SELECT id, name, age FROM staff ORDER BY id");
    }
}