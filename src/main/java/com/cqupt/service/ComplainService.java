package com.cqupt.service;

import com.cqupt.entity.Complain;

import java.util.List;

public interface ComplainService extends BaseService<Complain>{
    List<Complain> findName(List<String> company);
}
