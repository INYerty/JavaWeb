package org.inyert.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.inyert.mapper.LogListMapper;
import org.inyert.pojo.OperateLog;
import org.inyert.pojo.PageResult;
import org.inyert.service.LogListService;
import org.inyert.utils.CurrentHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogListServiceImpl implements LogListService {
    @Autowired
    private LogListMapper logListMapper;
    @Override
    public PageResult<OperateLog> page(OperateLog operateLog) {
        //1.设置分页参数(PageHelper)
        PageHelper.startPage(operateLog.getPage(), operateLog.getPageSize());
        operateLog.setOperateEmpName(CurrentHolder.getCurrentName());
        //2.查询所有
        List<OperateLog> logList = logListMapper.getLogList(operateLog);
        Page<OperateLog> p = (Page<OperateLog>) logList;

        return new PageResult<OperateLog>(p.getTotal(),p.getResult());
    }
}
