package com.cqupt.mapper;

import com.cqupt.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    User findByUsernameAndPassword(User user);

    List<User> findStudentAll();

    List<User> findEmployerAll();

    void deleteStudent(Integer id);

    void deleteEmployer(String name);
}
