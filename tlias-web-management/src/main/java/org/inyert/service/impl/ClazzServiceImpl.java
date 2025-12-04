package org.inyert.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.inyert.mapper.ClazzMapper;
import org.inyert.pojo.*;
import org.inyert.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;


    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        //1.设置分页参数(PageHelper)
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        //2.执行查询
        List<Clazz> ClazzList = clazzMapper.getClazzList(clazzQueryParam);
        Page<Clazz> p = (Page<Clazz>) ClazzList;
        return new PageResult<Clazz>(p.getTotal(),p.getResult());
    }

    @Override
    public void DeleteClazzById(Integer id) {
        clazzMapper.deleteClazzById(id);
    }

    @Override
    public void save(Clazz clazz) {
        clazzMapper.saveNewClazz(clazz);
    }

    @Override
    public ClazzResult getClazzById(Integer id) {
        ClazzResult clazzList = clazzMapper.listById(id);
        return clazzList;
    }

    @Override
    public void update(Clazz clazz) {
        //1.根据ID修改员工基本信息
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazz);
    }

    @Override
    public List<ClazzResult> getAllClazzList() {
        return clazzMapper.getAllClazzResultList();

    }
}
