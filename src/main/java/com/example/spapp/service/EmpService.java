package com.example.spapp.service;

import com.example.spapp.entity.Emp;
import com.example.spapp.entity.EmpDept;
import com.example.spapp.mapper.EmpMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {
    
    @Autowired
    private EmpMapper empMapper;
    
    public List<Emp> getAllEmps() {
        return empMapper.selectAll();
    }
    
    public Emp getEmpById(String id) {
        return empMapper.selectById(id);
    }
    
    public List<Emp> getEmpsByName(String name) {
        return empMapper.selectByName(name);
    }
    
    public int createEmp(Emp emp) {
        return empMapper.insert(emp);
    }
    
    public int deleteEmp(String id) {
        return empMapper.delete(id);
    }
    
    public List<EmpDept> getEmpDeptByName(String name) {
        return empMapper.selectEmpDeptByName(name);
    }
    
    public List<EmpDept> getAllEmpDept() {
        return empMapper.selectAllEmpDept();
    }
}

