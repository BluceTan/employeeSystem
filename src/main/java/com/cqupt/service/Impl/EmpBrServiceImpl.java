package com.cqupt.service.Impl;

import com.cqupt.entity.EmpBr;
import com.cqupt.mapper.BaseMapper;
import com.cqupt.mapper.EmpBrMapper;
import com.cqupt.service.EmpBrService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpBrServiceImpl extends BaseServiceImpl<EmpBr> implements EmpBrService {

    private static final Logger logger= LoggerFactory.getLogger(BaseServiceImpl.class);

    @Autowired
    private EmpBrMapper empBrMapper;

    @Override
    protected BaseMapper<EmpBr> getMapper() {
        return this.empBrMapper;
    }

    public List<EmpBr> findClass(Integer classfication){
       return empBrMapper.findClass(classfication);
    }

    public List<EmpBr> findName(String name){
        return empBrMapper.findName(name);
    }

    public List<String> findCompany(String name){ return empBrMapper.findCompany(name);}

   public boolean deleteName(String name){
       boolean flag = false;
       try {
           empBrMapper.deleteName(name);
           flag=true;
       } catch (Exception e) {
           logger.error("更新"+"失败!原因是:",e);
       }
       return flag;
   }
}
