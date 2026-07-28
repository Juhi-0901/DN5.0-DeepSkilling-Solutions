package com.cognizant.ormlearn;

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.service.CountryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class OrmLearnApplication {
    private static final Logger LOGGER = LoggerFactory.getLogger(OrmLearnApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(OrmLearnApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(CountryService service) {
        return args -> {
            LOGGER.info("--- Get country by code IN ---");
            LOGGER.info("{}", service.findByCode("IN"));

            LOGGER.info("--- All countries ---");
            for (Country c : service.findAll()) LOGGER.info("{}", c);

            LOGGER.info("--- Countries containing 'ou' (asc) ---");
            for (Country c : service.searchByName("ou")) LOGGER.info(" {} {}", c.getCode(), c.getName());

            LOGGER.info("--- Countries starting with Z ---");
            for (Country c : service.startingWith("Z")) LOGGER.info(" {} {}", c.getCode(), c.getName());

            LOGGER.info("--- Add new country XY = Xyzland ---");
            service.add(new Country("XY", "Xyzland"));
            LOGGER.info("After add: {} rows", service.findAll().size());
        };
    }
}
