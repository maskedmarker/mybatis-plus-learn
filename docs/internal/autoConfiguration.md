
```text
mybatis-plus使用时,不要同时启用mybatis的auto-config功能
```

```java
public class MybatisPlusAutoConfiguration implements InitializingBean {

    
    // 自定义了mybatis的SqlSessionFactory
    @Bean
    @ConditionalOnMissingBean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
        MybatisSqlSessionFactoryBean factory = new MybatisSqlSessionFactoryBean();
        // ...
        applyConfiguration(factory);  // 这里还使用了MybatisConfiguration(扩展了mybatis的Configuration)
        // ...
    }

    // 照搬了mybatis的SqlSessionTemplate
    @Bean
    @ConditionalOnMissingBean
    public SqlSessionTemplate sqlSessionTemplate(SqlSessionFactory sqlSessionFactory) {
        // ...
    }
}
```

```java
public class MybatisConfiguration extends Configuration {
    protected final MybatisMapperRegistry mybatisMapperRegistry = new MybatisMapperRegistry(this);  // 扩展了mybatis的MapperRegistry

    @Override
    public <T> void addMapper(Class<T> type) {
        mybatisMapperRegistry.addMapper(type);
    }
}
```
```java
public class MybatisMapperRegistry extends MapperRegistry {

    private final Configuration config;
    
    @Override
    public <T> void addMapper(Class<T> type) {
        if (type.isInterface()) {
            if (hasMapper(type)) {
                return;
            }
            boolean loadCompleted = false;
            try {
                knownMappers.put(type, new MybatisMapperProxyFactory<>(type));
                MybatisMapperAnnotationBuilder parser = new MybatisMapperAnnotationBuilder(config, type);  // 为这个类向Configuration注册MappedStatement
                parser.parse();
                loadCompleted = true;
            } finally {
                if (!loadCompleted) {
                    knownMappers.remove(type);
                }
            }
        }
    }
}
```

```java
public class MybatisMapperAnnotationBuilder extends MapperAnnotationBuilder {
    @Override
    public void parse() {
        // 如果用户的XxxMapper有自定义的@Selec/@Insert之类的自定义方法,向Configuration注册对应的MappedStatement
        // 用户的XxxMapper还继承了BaseMapper,所以也会将BaseMapper中所有的方法都向Configuration注册对应的MappedStatement
    }
}
```