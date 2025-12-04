package org.inyert.service;

import org.inyert.pojo.ClazzStudentData;
import org.inyert.pojo.GenderNum;
import org.inyert.pojo.JobOption;
import org.inyert.pojo.StudentDegree;

import java.util.List;
import java.util.Map;

public interface ReportService {
    //员工工作数据统计 统计员工职位人数
    JobOption getEmpJobData();
    //员工性别数据统计
    List<Map<String, Object>> getGenderNumData();

    ClazzStudentData getClazzStudentData();

    List<StudentDegree> getStudentDegreeData();
}
