package org.example.learn.mybatisplus.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.example.learn.mybatisplus.demo.entity.User;

import java.util.List;

public interface UserService extends IService<User> {

    List<User> listByName(String name);

    List<User> listByAgeRange(Integer minAge, Integer maxAge);
}