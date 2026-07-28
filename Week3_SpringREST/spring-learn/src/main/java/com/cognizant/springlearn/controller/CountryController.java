package com.cognizant.springlearn.controller;

import com.cognizant.springlearn.model.Country;
import com.cognizant.springlearn.service.CountryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/countries")
public class CountryController {

    private final CountryService service;
    public CountryController(CountryService service) { this.service = service; }

    @GetMapping
    public List<Country> all() { return service.getAll(); }

    @GetMapping("/{code}")
    public Country byCode(@PathVariable String code) { return service.getByCode(code); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Country create(@Valid @RequestBody Country c) { return service.add(c); }

    @PutMapping
    public Country update(@Valid @RequestBody Country c) { return service.update(c); }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> delete(@PathVariable String code) {
        service.delete(code);
        return ResponseEntity.noContent().build();
    }
}
