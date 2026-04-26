package com.ra.rezervation;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class RezervationApplicationTests {

    private static final Logger log = LoggerFactory.getLogger(RezervationApplicationTests.class);

    @Test
    void contextLoads() {
        log.info("Test Liftoff");
    }

}
