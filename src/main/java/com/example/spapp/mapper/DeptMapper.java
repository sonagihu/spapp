package com.example.spapp.mapper;

import com.example.spapp.entity.Dept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DeptMapper {
    List<Dept> selectAll();
    Dept selectByDeptno(@Param("deptno") String deptno);
    int insert(Dept dept);
    int delete(@Param("deptno") String deptno);
}

