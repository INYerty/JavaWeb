package org.inyert.controller;

import lombok.extern.slf4j.Slf4j;
import org.inyert.pojo.*;
import org.inyert.service.LogListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/log")
public class LogListController {
    @Autowired
    private LogListService logListService;
    @GetMapping("/page")
    public Result page(OperateLog operateLog){
        log.info("分页查询");
        PageResult<OperateLog> pageResult = logListService.page(operateLog);

        return Result.success(pageResult);
    }
}
