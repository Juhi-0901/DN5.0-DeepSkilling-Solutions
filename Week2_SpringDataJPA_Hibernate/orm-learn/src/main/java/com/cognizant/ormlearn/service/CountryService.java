package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.repository.CountryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CountryService {
    private final CountryRepository repo;
    public CountryService(CountryRepository repo) { this.repo = repo; }

    public List<Country> findAll() { return repo.findAll(); }
    public Country findByCode(String code) { return repo.findById(code).orElse(null); }
    public List<Country> searchByName(String fragment) { return repo.findByNameContainingIgnoreCaseOrderByNameAsc(fragment); }
    public List<Country> startingWith(String letter) { return repo.findByNameStartingWith(letter); }

    @Transactional
    public Country add(Country c) { return repo.save(c); }

    @Transactional
    public void delete(String code) { repo.deleteById(code); }
}
