package com.cqupt.service.Impl;


import com.cqupt.entity.SAE;
import com.cqupt.mapper.BaseMapper;
import com.cqupt.mapper.SAEMapper;
import com.cqupt.service.SAEService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SAEServiceImpl extends BaseServiceImpl<SAE> implements SAEService {

    private static final Logger logger= LoggerFactory.getLogger(BaseServiceImpl.class);
    @Autowired
    private SAEMapper saeMapper;

    @Override
    protected BaseMapper<SAE> getMapper() {
        return this.saeMapper;
    }

    public boolean updateByPrimaryKey(Integer id){
        boolean flag = false;
        try {
            saeMapper.updateByPrimaryKey(id);
            flag=true;
        } catch (Exception e) {
            logger.error("更新"+"失败!原因是:",e);
        }
        return flag;
    }

}
