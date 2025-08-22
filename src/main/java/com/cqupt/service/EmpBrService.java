package com.cqupt.service;

import com.cqupt.entity.EmpBr;

import java.util.List;

public interface EmpBrService extends BaseService<EmpBr>{
    List<EmpBr> findClass(Integer classfication);

    List<EmpBr> findName(String name);

    boolean deleteName(String name);

    List<String> findCompany(String name);
}
