package org.inyert.service;



import org.inyert.pojo.OperateLog;
import org.inyert.pojo.PageResult;
import org.springframework.stereotype.Service;

@Service
public interface LogListService {
    PageResult<OperateLog> page(OperateLog operateLog);
}