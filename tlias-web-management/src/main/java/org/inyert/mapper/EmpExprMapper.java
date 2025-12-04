package org.inyert.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.inyert.pojo.Emp;
import org.inyert.pojo.EmpExpr;

import java.util.List;

/*员工工作经历的Mapper接口*/
@Mapper
public interface EmpExprMapper {
    /*@Insert("insert into emp_expr(emp_id, begin, end, company, job)\n" +
            "    VALUES (37,'2020-01-01','2021-01-01','百度','java开发'),\n" +
            "           (37,'2021-01-01','2023-01-01','字节','java开发');")*/
    void insertBatch(List<EmpExpr> exprList);
    //根据员工ID批量删除员工工作经历信息
    void deleteByEmpIds(List<Integer> empIds);


}
