package org.inyert.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.inyert.mapper.StudentMapper;
import org.inyert.pojo.PageResult;
import org.inyert.pojo.Student;
import org.inyert.pojo.StudentQueryParam;
import org.inyert.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult<Student> getStuList(StudentQueryParam studentQueryParam) {
        //1.设置分页参数(PageHelper)
        PageHelper.startPage(studentQueryParam.getPage(),studentQueryParam.getPageSize());
        
        //2.执行查询
        List<Student> stuListPage = studentMapper.getStuListPage(studentQueryParam);
        Page<Student> p = (Page<Student>) stuListPage;
        return new PageResult<Student>(p.getTotal(),p.getResult());
    }

    @Override
    public void addStudent(Student student) {
        studentMapper.addStudent(student);
    }

    @Override
    public Student getStuById(Integer id) {
        Student student = studentMapper.getStuById(id);
        return student;
    }

    @Override
    public void updateStudentById(Student student) {

        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateStudent(student);
    }

    @Override
    public void deleteStudentByIds(List<Integer> ids) {
        studentMapper.deleteStudentByIds(ids);
    }

    @Override
    public void violation(Integer id, Integer score) {
        studentMapper.violation(id,score);
    }


}
