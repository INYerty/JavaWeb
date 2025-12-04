package org.inyert.service.impl;


import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.inyert.mapper.EmpExprMapper;
import org.inyert.mapper.EmpMapper;
import org.inyert.pojo.*;
import org.inyert.service.EmpLogService;
import org.inyert.service.EmpService;
import org.inyert.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;
    /*
    //原始分页查询操作
    @Override
    public PageResult<Emp> findEmpByPage(Integer page, Integer pageSize) {
        Integer start = (page-1)*pageSize;
        List<Emp> rows = empMapper.list(start , pageSize);
        long total = empMapper.count();
        return new PageResult<Emp>(total, rows);
    }*/





    //基于pageHelper的分页查询
    @Override
    /*public PageResult<Emp> page(Integer page, Integer pageSize,String name, Integer gender,LocalDate begin,LocalDate end) {
        //1.设置分页参数(PageHelper)
        PageHelper.startPage(page, pageSize);


        //2.执行查询
        List<Emp> empList = empMapper.list(name, gender, begin, end);

        //验证： PageHelper会自动进行分页操作，仅限于在他之后的第一个SQL查询语句，才会进行分页
        *//*List<Emp> empList2 = empMapper.list();*//*


        //3.解析查询结果并封装数据
        //PageHelper会自动进行分页操作，分页查询发结果，会返回到Page对象
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }*/


    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        //1.设置分页参数(PageHelper)
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());


        //2.执行查询
        List<Emp> empList = empMapper.list(empQueryParam);

        //验证： PageHelper会自动进行分页操作，仅限于在他之后的第一个SQL查询语句，才会进行分页
        /*List<Emp> empList2 = empMapper.list();*/


        //3.解析查询结果并封装数据
        //PageHelper会自动进行分页操作，分页查询发结果，会返回到Page对象
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(),p.getResult());
    }

    @Transactional(rollbackFor = {Exception.class}) //这个方法要进行事务控制 -- 默认出现运行时异常(RunTimeException)，才会回滚，否则不会回滚
    @Override
    public void save(Emp emp) throws Exception {
        try {
            //1.保存员工基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

/*            int i = 1/0;*/
/*        if(true){
            throw new Exception("出错了");
        }*/

            //2.保存员工工作经历信息
            List<EmpExpr> exprList = emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)){
                //遍历集合，为empId赋值
                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工："+emp);
            empLogService.insertLog(empLog);
        }
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void delete(List<Integer> ids) {
        //1. 批量删除员工基本信息
        empMapper.deleteById(ids);

        //2. 批量删除员工工作经历信息
        empExprMapper.deleteByEmpIds(ids);

    }

    @Override
    public Emp getInfo(Integer id) {
        Emp emp = empMapper.getByIdInfo(id);
        return emp;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        //1.根据ID修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

        //2.修改员工工作经历信息
        //2.1.删除员工原有工作经历信息
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        //2.2.保存员工新的工作经历信息
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            //遍历集合，为empId赋值
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(exprList);
        }

    }

    @Override
    public LoginInfo login(Emp emp) {
        //1.根据用户名和密码查询员工信息
        Emp e = empMapper.selectByUsernameAndPassword(emp);
        //2.判断员工信息是否为空
        if(e == null){
            log.info("用户名或密码错误");
            return null;
        }
        log.info("员工登录成功：{}", e);
        //生成JWT令牌
        Map<String,Object> claims = new HashMap<>();
        claims.put("id",e.getId());
        claims.put("username",e.getUsername());
        String jwt = JwtUtils.generateJwt(claims);
        return new LoginInfo(e.getId(),e.getUsername(),e.getName(),jwt);

    }


}
