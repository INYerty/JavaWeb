package org.inyert.controller;

import lombok.extern.slf4j.Slf4j;
import org.inyert.pojo.*;
import org.inyert.service.EmpService;
import org.inyert.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @GetMapping("empJobData")
    public Result getEmpJobData(){
        log.info("员工工作数据统计");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("empGenderData")
    public Result getGenderNumData(){
        log.info("员工性别数据统计");
        List<Map<String, Object>> Genderlist = reportService.getGenderNumData();
        return Result.success(Genderlist);
    }

    @GetMapping("/studentCountData")
    public Result getClazzStudentData(){
        log.info("班级学生数据统计");
        ClazzStudentData clazzStudentData = reportService.getClazzStudentData();
        return Result.success(clazzStudentData);
    }

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        log.info("班级学生学历数据统计");
        List<StudentDegree> studentDegreeList = reportService.getStudentDegreeData();
        return Result.success(studentDegreeList);
    }

}
