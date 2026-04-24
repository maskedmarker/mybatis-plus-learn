package org.example.learn.mybatisplus.demo.controller;

import org.example.learn.mybatisplus.demo.entity.User;
import org.example.learn.mybatisplus.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> list() {
        return userService.list();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @PostMapping
    public boolean create(@RequestBody User user) {
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        return userService.save(user);
    }

    @PutMapping("/{id}")
    public boolean update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        user.setUpdateTime(LocalDateTime.now());
        return userService.updateById(user);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return userService.removeById(id);
    }

    @GetMapping("/search/name")
    public List<User> searchByName(@RequestParam String name) {
        return userService.listByName(name);
    }

    @GetMapping("/search/age-range")
    public List<User> searchByAgeRange(@RequestParam Integer minAge, @RequestParam Integer maxAge) {
        return userService.listByAgeRange(minAge, maxAge);
    }
}