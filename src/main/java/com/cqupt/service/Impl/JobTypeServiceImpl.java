package com.cqupt.service.Impl;

import com.cqupt.entity.JobType;
import com.cqupt.mapper.BaseMapper;
import com.cqupt.mapper.JobTypeMapper;
import com.cqupt.service.JobTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobTypeServiceImpl extends BaseServiceImpl<JobType> implements JobTypeService {
    @Autowired
    private JobTypeMapper jobTypeMapper;

    @Override
    protected BaseMapper<JobType> getMapper() {
        return this.jobTypeMapper;
    }
}
