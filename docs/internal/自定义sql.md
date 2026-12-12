# mybatis-plus中自定义sql


```text
在 MyBatis-Plus 中，自定义 SQL 与原生 MyBatis 完全兼容。你可以直接使用 MyBatis 原生的注解和 XML，不需要额外的 SQL 注入器。

常见有三种方式：
1. Mapper 注解：@Select、@Update 等。
2. Mapper XML：编写独立的 SQL 文件。
3. 自定义 SQL + Wrapper：在自定义 SQL 中复用 MyBatis-Plus 的条件构造器。
```

## 使用注解定义 SQL

```java
@Mapper
public interface UserMapper extends BaseMapper<User> {

    @Select("SELECT * FROM user WHERE username = #{username}")
    User selectByUsername(@Param("username") String username);

    @Update("UPDATE user SET age = #{age} WHERE id = #{id}")
    int updateAge(@Param("id") Long id,
                  @Param("age") Integer age);
}
```


## 使用 XML 定义 SQL

新增xml文件 resources/mapper/UserMapper.xml
XML 的 namespace 必须与 Mapper 接口的全限定类名一致,SQL 的 id 必须与接口方法名一致.

```java
@Mapper
public interface UserMapper extends BaseMapper<User> {

    User selectByUsername(@Param("username") String username);

    List<User> selectUserList(@Param("minAge") Integer minAge);
}
```

```text
<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE mapper
    PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
    "http://mybatis.org/dtd/mybatis-3-mapper.dtd">

<mapper namespace="com.example.mapper.UserMapper">

    <select id="selectByUsername"
            resultType="com.example.entity.User">
        SELECT *
        FROM user
        WHERE username = #{username}
    </select>

    <select id="selectUserList"
            resultType="com.example.entity.User">
        SELECT *
        FROM user
        <where>
            <if test="minAge != null">
                AND age &gt;= #{minAge}
            </if>
        </where>
    </select>

</mapper>
```

## 自定义 SQL 结合 Wrapper

```java
public interface UserMapper extends BaseMapper<User> {

    @Select("""
        SELECT *
        FROM user
        ${ew.customSqlSegment}
        """)
    List<User> selectByCustom(@Param(Constants.WRAPPER) Wrapper<User> wrapper);
}
```
调用
```text
LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
wrapper.eq(User::getUsername, "zhangsan").ge(User::getAge, 18);
List<User> users = userMapper.selectByCustom(wrapper);
```