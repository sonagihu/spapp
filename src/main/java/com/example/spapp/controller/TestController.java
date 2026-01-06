package com.example.spapp.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {
    
    private static final Logger logger = LoggerFactory.getLogger(TestController.class);
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    @GetMapping("/tables")
    public List<Map<String, Object>> checkTables() {
        try {
            String sql = "SELECT name FROM sqlite_master WHERE type='table'";
            List<Map<String, Object>> tables = jdbcTemplate.queryForList(sql);
            logger.info("Tables found: {}", tables);
            return tables;
        } catch (Exception e) {
            logger.error("Error checking tables", e);
            throw e;
        }
    }
    
    @GetMapping("/dept-structure")
    public List<Map<String, Object>> checkDeptStructure() {
        try {
            String sql = "PRAGMA table_info(dept)";
            List<Map<String, Object>> columns = jdbcTemplate.queryForList(sql);
            logger.info("Dept table structure: {}", columns);
            return columns;
        } catch (Exception e) {
            logger.error("Error checking dept structure", e);
            throw e;
        }
    }
    
    @GetMapping("/emp-structure")
    public List<Map<String, Object>> checkEmpStructure() {
        try {
            String sql = "PRAGMA table_info(emp)";
            List<Map<String, Object>> columns = jdbcTemplate.queryForList(sql);
            logger.info("Emp table structure: {}", columns);
            return columns;
        } catch (Exception e) {
            logger.error("Error checking emp structure", e);
            throw e;
        }
    }
    
    @GetMapping("/schema")
    public Map<String, Object> checkAllSchema() {
        Map<String, Object> result = new HashMap<>();
        try {
            // 모든 테이블 목록
            String tablesSql = "SELECT name FROM sqlite_master WHERE type='table' ORDER BY name";
            List<Map<String, Object>> tables = jdbcTemplate.queryForList(tablesSql);
            result.put("tables", tables);
            
            // 각 테이블의 구조
            Map<String, List<Map<String, Object>>> tableStructures = new HashMap<>();
            for (Map<String, Object> table : tables) {
                String tableName = (String) table.get("name");
                String sql = "PRAGMA table_info(" + tableName + ")";
                List<Map<String, Object>> columns = jdbcTemplate.queryForList(sql);
                tableStructures.put(tableName, columns);
            }
            result.put("tableStructures", tableStructures);
            
            // CREATE TABLE 문 확인
            Map<String, String> createStatements = new HashMap<>();
            for (Map<String, Object> table : tables) {
                String tableName = (String) table.get("name");
                String sql = "SELECT sql FROM sqlite_master WHERE type='table' AND name='" + tableName + "'";
                List<Map<String, Object>> createSql = jdbcTemplate.queryForList(sql);
                if (!createSql.isEmpty() && createSql.get(0).get("sql") != null) {
                    createStatements.put(tableName, (String) createSql.get(0).get("sql"));
                }
            }
            result.put("createStatements", createStatements);
            
            return result;
        } catch (Exception e) {
            logger.error("Error checking schema", e);
            result.put("error", e.getMessage());
            return result;
        }
    }
}

