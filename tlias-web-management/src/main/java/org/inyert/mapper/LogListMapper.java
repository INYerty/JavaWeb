package org.inyert.mapper;


import org.apache.ibatis.annotations.Mapper;

import org.inyert.pojo.OperateLog;

import java.util.List;

@Mapper
public interface LogListMapper {
    //查询所有
    List<OperateLog> getLogList(OperateLog operateLog);
}
