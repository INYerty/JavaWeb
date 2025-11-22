package org.inyert.service;

import org.inyert.pojo.Dept;

import java.util.List;

public interface DeptService {
    //查询全部部门数据
    List<Dept> FindAll();
    void deleteDeptByid(Integer id);
    void addDept(Dept dept);
    void updateDept(Dept dept);
    List<Dept> getDeptById(Integer id);
}
