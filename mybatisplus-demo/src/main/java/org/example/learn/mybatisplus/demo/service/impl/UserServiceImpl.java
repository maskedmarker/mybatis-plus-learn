package org.example.learn.mybatisplus.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.learn.mybatisplus.demo.entity.User;
import org.example.learn.mybatisplus.demo.mapper.UserMapper;
import org.example.learn.mybatisplus.demo.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public List<User> listByName(String name) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(User::getName, name);
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<User> listByAgeRange(Integer minAge, Integer maxAge) {
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(User::getAge, minAge, maxAge);
        return baseMapper.selectList(queryWrapper);
    }
}