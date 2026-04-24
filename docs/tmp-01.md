

```text
mybatis-plus 是怎么在ServiceImpl中,设置baseMapper属性的?

简单说：baseMapper 是父类 ServiceImpl 里定义的一个泛型属性，由 Spring 自动按泛型类型注入，不需要子类手动写 @Autowired。下面分几层讲清楚。


二、你的 Service 实现类怎么关联上的
继承 ServiceImpl<UserMapper, User> 时，父类的泛型 M 就被确定为 UserMapper。
父类里的 @Autowired protected M baseMapper → 实际就是 UserMapper 类型的属性。
Spring 扫描到 UserServiceImpl 时，发现父类有 @Autowired 字段，按类型从容器中找到 UserMapper 的代理对象，赋值给 baseMapper。


三、UserMapper 的代理对象从哪来？
这是 MyBatis + Spring 的标准流程：
    启动类加 @MapperScan("xxx.mapper")，扫描所有 Mapper 接口。
    对每个 Mapper 接口（如 UserMapper），MyBatis 生成动态代理对象，实现接口方法。
    把这个代理对象放入 Spring 容器，Bean 类型就是 UserMapper。
    当 ServiceImpl 需要 UserMapper 类型的 Bean 时，Spring 直接注入这个代理对象。
```


```text
com.baomidou.mybatisplus.core.mapper.BaseMapper#selectList(com.baomidou.mybatisplus.core.conditions.Wrapper<T>) 是怎么实现的?




最终执行流程
你调用 mapper.selectList(wrapper)
     ↓
MyBatis 代理对象拦截方法
     ↓
MP 读取：实体表名 + 字段 + Wrapper 条件
     ↓
自动生成完整可执行 SQL
     ↓
MyBatis 执行 JDBC SQL 查询
     ↓
结果集映射成 List<T> 返回
```