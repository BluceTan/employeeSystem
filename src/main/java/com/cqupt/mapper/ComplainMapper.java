package com.cqupt.mapper;

import com.cqupt.entity.Complain;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ComplainMapper extends BaseMapper<Complain>{
    List<Complain> findName(List<String> company);
}
