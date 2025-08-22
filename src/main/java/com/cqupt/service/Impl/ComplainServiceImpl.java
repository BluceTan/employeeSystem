package com.cqupt.service.Impl;

import com.cqupt.entity.Complain;
import com.cqupt.mapper.BaseMapper;

import com.cqupt.mapper.ComplainMapper;
import com.cqupt.service.ComplainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplainServiceImpl extends BaseServiceImpl<Complain> implements ComplainService {
    @Autowired
    private ComplainMapper complainMapper;

    @Override
    protected BaseMapper<Complain> getMapper() {
        return this.complainMapper;
    }

    public List<Complain> findName(List<String> company){
        return complainMapper.findName(company);
    }
}
