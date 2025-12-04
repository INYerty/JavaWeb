package org.inyert.controller;

import lombok.extern.slf4j.Slf4j;
import org.inyert.mapper.EmpMapper;
import org.inyert.pojo.*;
import org.inyert.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@RestController
@Slf4j
/*员工管理的controller*/
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;
    @Autowired
    private EmpMapper empMapper;

    /*    *//*分页查询*//*
    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer pageSize,
                       String name, Integer gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end){
        log.info("分页查询: {},{},{},{},{},{}", page, pageSize,name, gender, begin, end);
        PageResult<Emp> pageResult = empService.page(page, pageSize, name, gender, begin, end);
        return Result.success(pageResult);
    }*/

    /*分页查询*/
    @GetMapping
    public Result page(EmpQueryParam empQueryParam){
        log.info("分页查询: {}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }



    //新增员工
    @PostMapping
    public Result save(@RequestBody Emp emp) throws Exception {
        log.info("新增员工: {}", emp);
        empService.save(emp);
        log.info("员工保存成功");
        return Result.success();
    }

    //删除员工:数组来接收
    @DeleteMapping
/*    public Result delete(Integer[] ids){
        log.info("删除员工: {}", Arrays.toString(ids));
        return Result.success();
    }*/
    //删除员工:集合来接收
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工: {}", ids);
        empService.delete(ids);
        return Result.success();
    }


    //根据ID查询员工信息
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("查询员工信息: {}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    //修改员工基本信息
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工信息{}", emp);
        empService.update(emp);
        return Result.success();
    }

    //查询全部员工
    @GetMapping("/list")
    public Result list(){
        log.info("查询全部员工");
        List<Emp> list = empMapper.listAll();
        return Result.success(list);
    }
}
