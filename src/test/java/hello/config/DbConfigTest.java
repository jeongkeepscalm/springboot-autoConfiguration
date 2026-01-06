package hello.config;

import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.TransactionManager;

import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
class DbConfigTest {

    @Autowired
    DataSource dataSource;

    @Autowired
    TransactionManager transactionManager;

    @Autowired
    JdbcTemplate jdbcTemplate;

    /**
     * TransactionManager 가 존재해야 @Transactional 사용 가능
     *
     * DbConfig.java 내 @Configuration 을 주석처리하여도
     * 스프링 부트가 자동으로 등록해준다.
     */
    @Test
    void checkBean() {
        log.info("dataSource={}", dataSource);
        log.info("transactionManager={}", transactionManager);
        log.info("jdbcTemplate={}", jdbcTemplate);

        Assertions.assertThat(dataSource).isNotNull();
        Assertions.assertThat(jdbcTemplate).isNotNull();
        Assertions.assertThat(transactionManager).isNotNull();
    }


}