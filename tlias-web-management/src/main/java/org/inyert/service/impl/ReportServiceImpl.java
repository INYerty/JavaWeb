package org.inyert.service.impl;

import org.inyert.mapper.EmpMapper;
import org.inyert.mapper.StudentMapper;
import org.inyert.pojo.ClazzStudentData;
import org.inyert.pojo.GenderNum;
import org.inyert.pojo.JobOption;
import org.inyert.pojo.StudentDegree;
import org.inyert.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        //1.调用Mapper接口，获取接口数据
        List<Map<String, Object>> list = empMapper.countEmpJobData();
        //2.组装结果并返回
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("number")).toList();

        return new JobOption(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getGenderNumData() {
        //1.调用Mapper接口，获取接口数据
        List<Map<String, Object>> list = empMapper.getGenderNumData();
        return list;
    }

    @Override
    public ClazzStudentData getClazzStudentData() {
        //1.调用Mapper接口，获取接口数据
        List<Map<String, Object>> list = studentMapper.getClazzStudentData();
        //2.组装结果并返回
        List<Object> clazzList = list.stream().map(dataMap -> dataMap.get("clazz_name")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total_students")).toList();
        return new ClazzStudentData(clazzList, dataList);
    }

    @Override
    public List<StudentDegree> getStudentDegreeData() {
        List<StudentDegree> studentDegreeData = studentMapper.getStudentDegreeData();
        return studentDegreeData;
    }
}
