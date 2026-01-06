package com.example.spapp.mapper;

import com.example.spapp.entity.Emp;
import com.example.spapp.entity.EmpDept;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmpMapper {
    List<Emp> selectAll();
    Emp selectById(@Param("id") String id);
    List<Emp> selectByName(@Param("name") String name);
    int insert(Emp emp);
    int delete(@Param("id") String id);
    List<EmpDept> selectEmpDeptByName(@Param("name") String name);
    List<EmpDept> selectAllEmpDept();
}

