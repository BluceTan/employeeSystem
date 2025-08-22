package com.cqupt.mapper;

import com.cqupt.entity.SAE;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SAEMapper extends BaseMapper<SAE>{
   void updateByPrimaryKey(Integer id);
}
