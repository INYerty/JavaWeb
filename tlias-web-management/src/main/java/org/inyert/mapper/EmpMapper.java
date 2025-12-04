package org.inyert.mapper;

import org.apache.ibatis.annotations.*;
import org.inyert.pojo.Emp;
import org.inyert.pojo.EmpQueryParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/*操作员工表的Mapper接口*/
@Mapper
public interface EmpMapper {
/*
//原始分页查询的SQL语句
@Select("select e.*,d.name as deptName from emp e left join dept d on e.dept_id = d.id " +
            "order by e.update_time desc limit #{page},#{pageSize}")
    public List<Emp> list(Integer page, Integer pageSize);//查询员工数据


    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    public long count();//查询员工数量*/

    //现在使用MyBatis的分页插件
    /*如果用了PageHelper，SQL语句后面不能加“；” 因为PageHelper在底层对SQL语句进行了拼接，
    将Limit拼接到了SQL语句的后面，加了“；”表示分隔，会导致SQL语句错误*/
    //SQL: select e.*,d.name as deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc;  LIMIT ?, ?
    /*@Select("select e.*,d.name as deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")
    public List<Emp> list();//查询员工数据*/

    /*@Select("select e.*,d.name as deptName from emp e left join dept d on e.dept_id = d.id\n" +
            "                              where e.name like '%#{name}%' and e.gender = #{gender} and e.entry_date between '2010-01-01' and '2020-01-01'\n" +
            "                              order by e.update_time desc")*/

    /*public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);*/

    /*条件查询员工信息*/
    public List<Emp> list(EmpQueryParam empQueryParam);


    //新增员工基本信息
    @Options(useGeneratedKeys = true, keyProperty = "id") //获取到生成的主键值
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)\n" +
            "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime});")
    void insert(Emp emp);

    //批量删除员工基本信息
    void deleteById(List<Integer> ids);



    //根据ID查询回显员工信息以及员工工作经历信息

    Emp getByIdInfo(Integer id);

    //根据ID修改员工基本信息
    void updateById(Emp emp);
    @MapKey("pos")
    List<Map<String,Object>> countEmpJobData();
    @MapKey("gender")
    List<Map<String, Object>> getGenderNumData();

    List<Emp> listAll();

    @Select("SELECT * FROM emp WHERE username = #{username} AND password = #{password}")
    Emp selectByUsernameAndPassword(Emp emp);

}


