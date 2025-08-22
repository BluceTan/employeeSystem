package com.cqupt.mapper;

import com.cqupt.entity.EmpBr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpBrMapper extends BaseMapper<EmpBr>{
    List<EmpBr> findClass(Integer classfication);

    List<EmpBr> findName(String name);

    void deleteName(String name);

    List<String> findCompany(String name);
}
