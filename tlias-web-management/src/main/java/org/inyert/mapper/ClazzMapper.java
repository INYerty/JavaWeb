package org.inyert.mapper;


import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.inyert.pojo.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface ClazzMapper {
    //分页查询班级
    public List<Clazz> getClazzList(ClazzQueryParam clazzQueryParam);

    void deleteClazzById(Integer id);

    void saveNewClazz(Clazz clazz);

    ClazzResult listById(Integer id);

    void updateById(Clazz clazz);

    List<ClazzResult> getAllClazzResultList();
}
