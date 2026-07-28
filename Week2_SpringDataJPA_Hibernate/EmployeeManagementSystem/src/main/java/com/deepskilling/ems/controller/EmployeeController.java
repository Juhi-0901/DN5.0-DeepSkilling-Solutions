package com.deepskilling.ems.controller;

import com.deepskilling.ems.model.Employee;
import com.deepskilling.ems.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;
    public EmployeeController(EmployeeService service) { this.service = service; }

    @GetMapping public List<Employee> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> one(@PathVariable Long id) {
        Employee e = service.findById(id);
        return e == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(e);
    }

    @PostMapping public Employee create(@RequestBody Employee e) { return service.save(e); }
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee upd) {
        Employee existing = service.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setName(upd.getName()); existing.setEmail(upd.getEmail()); existing.setSalary(upd.getSalary());
        return ResponseEntity.ok(service.save(existing));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/search")
    public List<Employee> search(@RequestParam String q) { return service.search(q); }

    @GetMapping("/paged")
    public Page<Employee> paged(@RequestParam String department, @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "name") String sortBy) {
        return service.pageByDepartment(department, page, size, sortBy);
    }
}
