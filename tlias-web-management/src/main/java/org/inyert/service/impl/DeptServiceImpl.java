package org.inyert.service.impl;

import org.inyert.mapper.DeptMapper;
import org.inyert.pojo.Dept;
import org.inyert.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    @Autowired
    private DeptMapper deptMapper;
    @Override

    public List<Dept> FindAll() {
        return deptMapper.findAll();
    }

    public void deleteDeptByid(Integer id){
        deptMapper.deleteDeptByid(id);
    }
    public void addDept(Dept dept) {
        deptMapper.addDept(dept);
    }

    public void updateDept(Dept dept) {
        //补全基础的属性 - update_time
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateDept(dept);
    }

    public List<Dept> getDeptById(Integer id) {
        return deptMapper.findDeptById(id);
    }


}
