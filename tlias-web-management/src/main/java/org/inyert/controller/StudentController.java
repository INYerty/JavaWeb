package org.inyert.controller;

import lombok.extern.slf4j.Slf4j;
import org.inyert.pojo.PageResult;
import org.inyert.pojo.Result;
import org.inyert.pojo.Student;
import org.inyert.pojo.StudentQueryParam;
import org.inyert.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {


    @Autowired
    private StudentService studentService;
    //分页查询学员
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询学员");
        PageResult<Student> stuList = studentService.getStuList(studentQueryParam);
        return Result.success(stuList);
    }


    //添加学员
    //因为传递的是一个Json数据 所以要用RequestBody注解
    @PostMapping
    public Result save(@RequestBody Student student){
        log.info("添加学员: {}", student);
        studentService.addStudent(student);
        return Result.success();
    }

    //根据id查询学员(实现查询回显)
    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id){
        log.info("查询学员: {}", id);
        Student student = studentService.getStuById(id);
        return Result.success(student);
    }

    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学员: {}", student);
        studentService.updateStudentById(student);
        return Result.success();
    }

    @DeleteMapping("/{ids}")
    public Result deleteByIds(@PathVariable String ids){
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(Integer::parseInt)
                .toList();

        log.info("删除学员: {}", ids);
        studentService.deleteStudentByIds(idList);
        return Result.success();
    }

    //违反处理
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score){
        studentService.violation(id, score);
        return Result.success();
    }

}
