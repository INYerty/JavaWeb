package org.inyert.service;

import org.inyert.pojo.Emp;
import org.inyert.pojo.EmpQueryParam;
import org.inyert.pojo.LoginInfo;
import org.inyert.pojo.PageResult;
import org.springframework.format.annotation.DateTimeFormat;

import javax.management.Query;
import java.time.LocalDate;
import java.util.List;

public interface EmpService {
        /*PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);*/
        PageResult<Emp> page(EmpQueryParam empQueryParam);

        void save(Emp emp) throws Exception; //新增员工

        //批量删除员工信息
        void delete(List<Integer> ids);


        //根据id查询员工信息
        Emp getInfo(Integer id);
        //修改员工信息
        void update(Emp emp);

        LoginInfo login(Emp emp);
}
