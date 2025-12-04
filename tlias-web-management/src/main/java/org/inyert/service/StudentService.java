package org.inyert.service;

import org.inyert.pojo.PageResult;
import org.inyert.pojo.Student;
import org.inyert.pojo.StudentQueryParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {
    PageResult<Student> getStuList(StudentQueryParam studentQueryParam);

    void addStudent(Student student);

    Student getStuById(Integer id);

    void updateStudentById(Student student);

    void deleteStudentByIds(List<Integer> ids);

    void violation(Integer id, Integer score);
}
