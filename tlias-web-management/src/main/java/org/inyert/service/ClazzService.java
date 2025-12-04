package org.inyert.service;

import org.inyert.pojo.Clazz;
import org.inyert.pojo.ClazzQueryParam;
import org.inyert.pojo.ClazzResult;
import org.inyert.pojo.PageResult;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public interface ClazzService {
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    void DeleteClazzById(Integer id);

    void save(Clazz clazz);

    ClazzResult getClazzById(Integer id);

    void update(Clazz clazz);

    List<ClazzResult> getAllClazzList();
}
