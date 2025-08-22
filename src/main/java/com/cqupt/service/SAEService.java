package com.cqupt.service;

import com.cqupt.entity.SAE;

public interface SAEService extends BaseService<SAE>{
    boolean updateByPrimaryKey(Integer id);
}
