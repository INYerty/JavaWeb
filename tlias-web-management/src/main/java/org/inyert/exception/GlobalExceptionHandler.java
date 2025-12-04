package org.inyert.exception;

import lombok.extern.slf4j.Slf4j;
import org.apache.logging.log4j.message.Message;
import org.inyert.pojo.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

//全局异常处理器
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("程序出错了~",e);
        return Result.error("出错了,请联系管理员~");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("出错了",e);
        String msg = e.getMessage();
        int i = msg.indexOf("Duplicate entry");
        String errmsg = msg.substring(i);
        String[] s = errmsg.split(" ");
        return Result.error(s[2]+"已存在");
    }
}
