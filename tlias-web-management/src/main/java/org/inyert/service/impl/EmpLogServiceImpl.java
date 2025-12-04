package org.inyert.service.impl;

import org.inyert.mapper.EmpLogMapper;
import org.inyert.pojo.EmpLog;
import org.inyert.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpLogServiceImpl implements EmpLogService {

    @Autowired
    private EmpLogMapper empLogMapper;

    //REQUIRES_NEW：需要在一个新的事务中运行，无论如何都要创建一个新的事务
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void insertLog(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}

/*
REQUIRED(0),有就加，无就创建
SUPPORTS(1), 有就运行，无就不运行
MANDATORY(2), 有就运行，无就抛异常
REQUIRES_NEW(3), 怎么着都要新创建一个事务
NOT_SUPPORTED(4), 运行时，不支持事务
NEVER(5),不支持事务
 */
