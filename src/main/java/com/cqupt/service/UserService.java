package com.cqupt.service;

import com.cqupt.entity.User;

import java.util.List;

public interface UserService extends BaseService<User> {
    User findByUsernameAndPassword(User user);

    List<User> findStudentAll();

    List<User> findEmployerAll();

    boolean deleteStudent(Integer id);

    boolean deleteEmployer(String name);
}
