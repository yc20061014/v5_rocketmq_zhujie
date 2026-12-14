package com.example.demo.infrastructure.mybatis;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.OptimisticLockerInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class MyBatisPlusConfig {

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        // 创建拦截器核心
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 创建分页内部拦截器，并指定数据库类型为 MySQL
        PaginationInnerInterceptor paginationInterceptor = new PaginationInnerInterceptor(DbType.MYSQL);
        // 设置溢出保护：页码超过总页数时自动回到第一页（默认 false 会返回空）
        paginationInterceptor.setOverflow(true);
        // 单页最大条数限制：防止前端传一个超大 pageSize 把数据库查崩
        paginationInterceptor.setMaxLimit(100L);
        // 把分页内部拦截器加入核心拦截器
        interceptor.addInnerInterceptor(paginationInterceptor);
        // 注册乐观锁插件
        interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());
        //返回核心拦截器
        return interceptor;
    }

    @Bean
    public MetaObjectHandler metaObjectHandler() {
        return new MetaObjectHandler() {
            // 在需要填充字段的实体类中添加 @TableField(fill = FieldFill.INSERT)的注解
            // 当创建对象为null时，自动填充当前给予的数值（详情可以去看 我写的笔记:对于@TableField注解）
            @Override
            public void insertFill(MetaObject metaObject) {
                // 第一个参数
                // 第二个参数: entity中的字段名（是java中的字段名，不是数据库表中的字段名）
                // 第三个参数: 字段的类型(就是你entity里面的字段类型)
                // 第四个参数: 要填充的值
                this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, LocalDateTime.now());
                this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
                this.strictInsertFill(metaObject, "deleted", Integer.class, 0);
                this.strictInsertFill(metaObject, "version", Integer.class, 0);
            }
            // 在需要填充字段的实体类中添加 @TableField(fill = FieldFill.INSERT_UPDATE)的注解
            // 当更新对象为null时，自动填充当前给予的数值
            @Override
            public void updateFill(MetaObject metaObject) {
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, LocalDateTime.now());
            }
        };
    }
}