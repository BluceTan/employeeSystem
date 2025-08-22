package com.cqupt.service.Impl;

import com.cqupt.entity.User;
import com.cqupt.mapper.BaseMapper;
import com.cqupt.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cqupt.service.UserService;

import java.util.List;

@Service
public class UserServiceImpl extends BaseServiceImpl<User> implements UserService {

    private static final Logger logger= LoggerFactory.getLogger(BaseServiceImpl.class);
    //mybatis
    @Autowired
    private UserMapper userMapper;

    @Override
    protected BaseMapper<User> getMapper() {
        return this.userMapper;
    }

    /**
     * @param user 用户实体
     * @return 查询结果
     */
    @Override
    public User findByUsernameAndPassword(User user) {
            System.out.println("findByUsernameAndPassword");
            User user1 = userMapper.findByUsernameAndPassword(user);
            return user1;
    }

    public List<User> findStudentAll(){
        return userMapper.findStudentAll();
    }

    public List<User> findEmployerAll(){
        return userMapper.findEmployerAll();
    }

    public boolean deleteStudent(Integer id){
        boolean flag = false;
        try {
           userMapper.deleteStudent(id);
            flag=true;
        } catch (Exception e) {
            logger.error("更新"+"失败!原因是:",e);
        }
        return flag;
    }

    public boolean deleteEmployer(String name){
        boolean flag = false;
        try {
            userMapper.deleteEmployer(name);
            flag=true;
        } catch (Exception e) {
            logger.error("更新"+"失败!原因是:",e);
        }
        return flag;
    }
}

