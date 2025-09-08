package com.example.demo.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
public class TxConfig {

    @Autowired
    private DataSource dataSource;

    @Bean(name="jpaTransactionManager")
    public JpaTransactionManager jpaTransactionManager(EntityManagerFactory entityManagerFactory) {
        //트랜잭션 기본 코드 작성
        JpaTransactionManager transactionManager = new JpaTransactionManager(); // JPA 트랜잭션 매니저 객체 생성
        transactionManager.setEntityManagerFactory(entityManagerFactory); // JPA에서 엔티티를 관리하고 DB와 상호작용하는 핵심 객체 EntityManagerFactory 설정
        transactionManager.setDataSource(dataSource); //사용할 Datasource를 설정 (DB 커넥션 정보)
        return transactionManager; //transactionManager 를 Bean으로 등록
    }

}

