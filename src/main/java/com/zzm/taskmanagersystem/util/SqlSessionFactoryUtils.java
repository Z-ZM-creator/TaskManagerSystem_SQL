package com.zzm.taskmanagersystem.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.InputStream;

public class SqlSessionFactoryUtils {
    private static final SqlSessionFactory SQL_SESSION_FACTORY = buildSqlSessionFactory();

    private SqlSessionFactoryUtils() {
    }

    public static SqlSession getSqlSession() {
        return SQL_SESSION_FACTORY.openSession(true);
    }

    private static SqlSessionFactory buildSqlSessionFactory() {
        try (InputStream inputStream = Resources.getResourceAsStream("mybatis-config.xml")) {
            return new SqlSessionFactoryBuilder().build(inputStream);
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
