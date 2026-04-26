package com.ra.rezervation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RezervationApplication {

    private static final Logger log = LoggerFactory.getLogger(RezervationApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(RezervationApplication.class, args);
        log.info("Liftoff");
    }

}
