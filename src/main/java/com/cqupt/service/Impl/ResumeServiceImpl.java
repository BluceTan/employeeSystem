package com.cqupt.service.Impl;

import com.cqupt.entity.Resume;
import com.cqupt.mapper.BaseMapper;
import com.cqupt.mapper.ResumeMapper;
import com.cqupt.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ResumeServiceImpl extends BaseServiceImpl<Resume> implements ResumeService {
    @Autowired
    private ResumeMapper resumeMapper;

    @Override
    protected BaseMapper<Resume> getMapper() {
        return this.resumeMapper;
    }
}
