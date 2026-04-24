package org.example.learn.mybatisplus.demo;

import org.example.learn.mybatisplus.demo.entity.User;
import org.example.learn.mybatisplus.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MybatisPlusDemoApplicationTests {

    @Autowired
    private UserService userService;

    @Test
    void contextLoads() {
        assertNotNull(userService);
    }

    @Test
    void testListAllUsers() {
        List<User> users = userService.list();
        assertNotNull(users);
        assertTrue(users.size() >= 3);
    }

    @Test
    void testGetUserById() {
        User user = userService.getById(1L);
        assertNotNull(user);
        assertEquals("张三", user.getName());
    }

    @Test
    void testCreateUser() {
        User user = new User();
        user.setName("赵六");
        user.setAge(22);
        user.setEmail("zhaoliu@example.com");
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        
        boolean result = userService.save(user);
        assertTrue(result);
        assertNotNull(user.getId());
        
        User savedUser = userService.getById(user.getId());
        assertEquals("赵六", savedUser.getName());
    }

    @Test
    void testUpdateUser() {
        User user = userService.getById(1L);
        assertNotNull(user);
        
        user.setName("张三更新");
        user.setAge(26);
        user.setUpdateTime(LocalDateTime.now());
        
        boolean result = userService.updateById(user);
        assertTrue(result);
        
        User updatedUser = userService.getById(1L);
        assertEquals("张三更新", updatedUser.getName());
        assertEquals(26, updatedUser.getAge());
    }

    @Test
    void testDeleteUser() {
        User user = new User();
        user.setName("测试用户");
        user.setAge(30);
        user.setEmail("test@example.com");
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        
        userService.save(user);
        Long userId = user.getId();
        
        boolean result = userService.removeById(userId);
        assertTrue(result);
        
        User deletedUser = userService.getById(userId);
        assertNull(deletedUser);
    }

    @Test
    void testSearchByName() {
        List<User> users = userService.listByName("张");
        assertNotNull(users);
        assertFalse(users.isEmpty());
    }

    @Test
    void testSearchByAgeRange() {
        List<User> users = userService.listByAgeRange(25, 30);
        assertNotNull(users);
        assertFalse(users.isEmpty());
    }
}