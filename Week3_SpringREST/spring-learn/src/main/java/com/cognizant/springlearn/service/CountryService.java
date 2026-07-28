package com.cognizant.springlearn.service;

import com.cognizant.springlearn.exception.NotFoundException;
import com.cognizant.springlearn.model.Country;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CountryService {

    private final List<Country> countries = new ArrayList<>();

    public CountryService() {
        countries.add(new Country("US","United States"));
        countries.add(new Country("DE","Germany"));
        countries.add(new Country("IN","India"));
        countries.add(new Country("JP","Japan"));
    }

    @Transactional public List<Country> getAll() { return countries; }
    @Transactional public Country getByCode(String code) {
        return countries.stream().filter(c -> c.getCode().equalsIgnoreCase(code)).findFirst()
                .orElseThrow(() -> new NotFoundException("Country not found: " + code));
    }
    @Transactional public Country add(Country c) { countries.add(c); return c; }
    @Transactional public Country update(Country c) {
        Country existing = getByCode(c.getCode());
        existing.setName(c.getName());
        return existing;
    }
    @Transactional public void delete(String code) { countries.removeIf(c -> c.getCode().equalsIgnoreCase(code)); }
}
