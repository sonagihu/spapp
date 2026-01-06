package com.example.spapp.controller;

import com.example.spapp.entity.Emp;
import com.example.spapp.entity.EmpDept;
import com.example.spapp.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emp")
public class EmpController {
    
    @Autowired
    private EmpService empService;
    
    @GetMapping
    public ResponseEntity<List<Emp>> getAllEmps() {
        List<Emp> emps = empService.getAllEmps();
        return ResponseEntity.ok(emps);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Emp> getEmpById(@PathVariable String id) {
        Emp emp = empService.getEmpById(id);
        if (emp != null) {
            return ResponseEntity.ok(emp);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Emp>> getEmpsByName(@PathVariable String name) {
        List<Emp> emps = empService.getEmpsByName(name);
        return ResponseEntity.ok(emps);
    }
    
    @PostMapping
    public ResponseEntity<Emp> createEmp(@RequestBody Emp emp) {
        int result = empService.createEmp(emp);
        if (result > 0) {
            return ResponseEntity.status(HttpStatus.CREATED).body(emp);
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmp(@PathVariable String id) {
        int result = empService.deleteEmp(id);
        if (result > 0) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/join")
    public ResponseEntity<List<EmpDept>> getAllEmpDept() {
        List<EmpDept> empDepts = empService.getAllEmpDept();
        return ResponseEntity.ok(empDepts);
    }
    
    @GetMapping("/join/name/{name}")
    public ResponseEntity<List<EmpDept>> getEmpDeptByName(@PathVariable String name) {
        List<EmpDept> empDepts = empService.getEmpDeptByName(name);
        return ResponseEntity.ok(empDepts);
    }
}

