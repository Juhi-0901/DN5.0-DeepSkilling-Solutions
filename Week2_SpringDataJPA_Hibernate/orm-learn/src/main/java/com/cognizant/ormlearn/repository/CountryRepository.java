package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CountryRepository extends JpaRepository<Country, String> {

    // Handson 1: text-search countries containing fragment, then ascending
    List<Country> findByNameContainingIgnoreCase(String fragment);
    List<Country> findByNameContainingIgnoreCaseOrderByNameAsc(String fragment);
    // Handson 1: alphabet-index
    List<Country> findByNameStartingWith(String prefix);

    // HQL and native-query examples (Handson 3)
    @Query(value = "SELECT c FROM Country c WHERE LENGTH(c.name) > :n")
    List<Country> withNameLongerThan(int n);

    @Query(value = "SELECT * FROM country WHERE co_name LIKE %:frag%", nativeQuery = true)
    List<Country> nativeContaining(String frag);
}
