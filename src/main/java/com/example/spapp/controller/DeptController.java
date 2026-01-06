package com.example.spapp.controller;

import com.example.spapp.entity.Dept;
import com.example.spapp.service.DeptService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dept")
public class DeptController {
    
    private static final Logger logger = LoggerFactory.getLogger(DeptController.class);
    
    @Autowired
    private DeptService deptService;
    
    @GetMapping
    public ResponseEntity<List<Dept>> getAllDepts() {
        List<Dept> depts = deptService.getAllDepts();
        return ResponseEntity.ok(depts);
    }
    
    @GetMapping("/{deptno}")
    public ResponseEntity<Dept> getDeptByDeptno(@PathVariable String deptno) {
        Dept dept = deptService.getDeptByDeptno(deptno);
        if (dept != null) {
            return ResponseEntity.ok(dept);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<Dept> createDept(@RequestBody Dept dept) {
        try {
            logger.info("Received dept: deptno={}, deptnm={}", dept.getDeptno(), dept.getDeptnm());
            
            if (dept.getDeptno() == null || dept.getDeptnm() == null) {
                logger.error("deptno or deptnm is null");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
            
            int result = deptService.createDept(dept);
            logger.info("Insert result: {}", result);
            
            if (result > 0) {
                return ResponseEntity.status(HttpStatus.CREATED).body(dept);
            }
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        } catch (Exception e) {
            logger.error("Error creating dept", e);
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @DeleteMapping("/{deptno}")
    public ResponseEntity<Void> deleteDept(@PathVariable String deptno) {
        int result = deptService.deleteDept(deptno);
        if (result > 0) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

