package com.example.spapp.service;

import com.example.spapp.entity.Dept;
import com.example.spapp.mapper.DeptMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DeptService {
    
    private static final Logger logger = LoggerFactory.getLogger(DeptService.class);
    
    @Autowired
    private DeptMapper deptMapper;
    
    public List<Dept> getAllDepts() {
        return deptMapper.selectAll();
    }
    
    public Dept getDeptByDeptno(String deptno) {
        return deptMapper.selectByDeptno(deptno);
    }
    
    @Transactional
    public int createDept(Dept dept) {
        try {
            logger.info("Creating dept: deptno={}, deptnm={}", dept.getDeptno(), dept.getDeptnm());
            int result = deptMapper.insert(dept);
            logger.info("Insert result: {}", result);
            return result;
        } catch (Exception e) {
            logger.error("Error in createDept", e);
            throw e;
        }
    }
    
    public int deleteDept(String deptno) {
        return deptMapper.delete(deptno);
    }
}

