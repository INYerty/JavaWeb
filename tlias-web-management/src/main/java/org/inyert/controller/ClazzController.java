package org.inyert.controller;

import lombok.extern.slf4j.Slf4j;
import org.inyert.pojo.*;
import org.inyert.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    @Autowired
    private ClazzService clazzService;

    @GetMapping
    public Result list(ClazzQueryParam clazzQueryParam){
        log.info("班级列表查询");
        PageResult<Clazz> clazzList = clazzService.page(clazzQueryParam);
        return Result.success(clazzList);
    }

    //根据ID删除班级
    @DeleteMapping("/{id}")
    public Result DeleteClazzById(@PathVariable Integer id){
        log.info("删除班级{}",id);
        clazzService.DeleteClazzById(id);
        return Result.success();
    }

    //新增班级
    @PostMapping
    public Result save(@RequestBody Clazz clazz){
        log.info("新增班级: {}", clazz);
        clazzService.save(clazz);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id){
        log.info("查询班级{}",id);
        ClazzResult clazzList = clazzService.getClazzById(id);
        return Result.success(clazzList);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("修改班级: {}", clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result getAllClazzList(){
        log.info("查询所有班级列表");
        List<ClazzResult> clazzList = clazzService.getAllClazzList();
        return Result.success(clazzList);
    }

}
