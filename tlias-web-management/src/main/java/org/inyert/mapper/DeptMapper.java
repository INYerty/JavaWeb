package org.inyert.mapper;

import org.apache.ibatis.annotations.*;
import org.inyert.pojo.Dept;

import java.util.List;

@Mapper
public interface DeptMapper {
/*    当我们在select操作的时候，MyBatis会默认将这个结果集的每个字段都映射到一个Dept对象的属性中。
    但是，这个字段的属性名，和Dept对象的属性名不一致，会导致映射失败，结果为null。
    解决方法：
    1.将字段的属性名改为一致的。
    2.将SQL语句中的子段起一个别名"...as..."
    3.可以在配置文件中引入驼峰映射，在mybatis-config.xml中配置 mapping-underscore-to-camelcase="true"*/

    /*方式一： @Result(column = "student_id", property = "studentId") /
    /*方式二：：  @Select("select id, name, create_time as createTime, update_time as updateTime from dept order by update_time desc;")*/

    /*方式三：具体配置见application.yml*/
    @Select("select id, name, create_time, update_time from dept order by update_time desc;")
    List<Dept> findAll();
    /*#{id}会替换为?id的形式，生成原编译的SQL*/
    @Delete("delete from dept where id =#{id}")
    void deleteDeptByid(Integer id);

    //新增数据
    @Insert("insert into dept(name, create_time, update_time) values ( #{name} , now() ,now())")
    public void addDept(Dept dept);

    //修改部门数据
    @Update("update dept set name = #{name} ,update_time = #{updateTime} where id = #{id}")
    public void updateDept(Dept dept);

    //根据id查询部门数据
    @Select("select id, name, create_time, update_time from dept where id = #{id}")
    public List<Dept> findDeptById(Integer id);


}