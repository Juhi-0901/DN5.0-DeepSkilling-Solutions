package com.cognizant.springlearn;

import com.cognizant.springlearn.model.Country;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringLearnApplication {
    private static final Logger LOGGER = LoggerFactory.getLogger(SpringLearnApplication.class);

    public static void main(String[] args) {
        LOGGER.info("Starting Spring Learn App");
        SpringApplication.run(SpringLearnApplication.class, args);
        LOGGER.info("Started");

        // Exercise 1 in doc 1: load country from spring configuration XML
        try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("country.xml")) {
            Country c = ctx.getBean(Country.class);
            LOGGER.info("Loaded country: {} - {}", c.getCode(), c.getName());
        }
    }
}
