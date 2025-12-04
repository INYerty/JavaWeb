package org.inyert.mapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.inyert.pojo.ClazzStudentData;
import org.inyert.pojo.Student;
import org.inyert.pojo.StudentDegree;
import org.inyert.pojo.StudentQueryParam;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    List<Student> getStuListPage(StudentQueryParam studentQueryParam);

    void addStudent(Student student);

    Student getStuById(Integer id);

    void updateStudent(Student student);

    void deleteStudentByIds(List<Integer> ids);

    void violation(Integer id, Integer score);

    @MapKey("name")
    List<Map<String, Object>> getClazzStudentData();

    List<StudentDegree> getStudentDegreeData();
}
