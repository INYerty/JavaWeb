package org.inyert.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class StudentQueryParam {
    private String name;// 姓名
    private Integer degree;// 学历
    private Integer clazzId;// 班级ID
    private Integer page = 1; // 当前页码
    private Integer pageSize = 10; // 每页显示记录数
}
