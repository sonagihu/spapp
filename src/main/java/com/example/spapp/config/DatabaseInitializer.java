package com.example.spapp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

@Component
public class DatabaseInitializer implements CommandLineRunner {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @Override
    public void run(String... args) throws Exception {
        // SQLite 외래 키 활성화
        jdbcTemplate.execute("PRAGMA foreign_keys = ON");
        
        // schema.sql 파일 읽기
        ClassPathResource resource = new ClassPathResource("schema.sql");
        String sql;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            sql = reader.lines().collect(Collectors.joining("\n"));
        }
        
        // SQL 문을 세미콜론으로 분리하여 실행
        String[] statements = sql.split(";");
        for (String statement : statements) {
            String trimmed = statement.trim();
            if (!trimmed.isEmpty() && !trimmed.startsWith("--")) {
                try {
                    jdbcTemplate.execute(trimmed);
                    System.out.println("Executed: " + trimmed.substring(0, Math.min(50, trimmed.length())) + "...");
                } catch (Exception e) {
                    // 테이블이 이미 존재하는 경우 무시 (CREATE TABLE IF NOT EXISTS)
                    if (e.getMessage() != null && e.getMessage().contains("already exists")) {
                        System.out.println("Table already exists, skipping: " + trimmed.substring(0, Math.min(30, trimmed.length())));
                    } else {
                        System.err.println("Error executing SQL: " + trimmed);
                        System.err.println(e.getMessage());
                        e.printStackTrace();
                    }
                }
            }
        }
        
        System.out.println("Database initialized successfully");
    }
}

