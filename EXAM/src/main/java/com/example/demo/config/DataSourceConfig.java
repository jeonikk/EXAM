package com.example.demo.config;

import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

	@Bean
	public HikariDataSource dataSource()
	{
        //HikariDataSource 사용할 것
        HikariDataSource dataSource = new HikariDataSource();
        //Mysql Connection
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver"); // 사용할 JDBC 드라이버 클래스 지정 (MySQL용 드라이버)
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/testdb"); // jdbc:mysql://호스트:포트/DB이름
        // Id : root
        dataSource.setUsername("root");
        // Pw : 1234
        dataSource.setPassword("1234");
        return dataSource;  // 완성된 DataSource 객체를 Spring 컨테이너에 Bean으로 등록
	}

}
