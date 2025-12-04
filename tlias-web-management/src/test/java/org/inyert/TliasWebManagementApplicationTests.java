package org.inyert;

import org.inyert.mapper.DeptMapper;
import org.inyert.mapper.EmpMapper;
import org.inyert.pojo.Dept;
import org.inyert.service.DeptService;
import org.inyert.service.EmpService;
import org.inyert.service.impl.DeptServiceImpl;
import org.inyert.service.impl.EmpServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
class TliasWebManagementApplicationTests {
    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private EmpMapper EmpMapper;

    @Autowired
    private EmpService empService;
/*    @Test
    public void testFindEmpByPage() {
        EmpMapper.list(0, 5);
        empService.getNum();
    }*/

}
