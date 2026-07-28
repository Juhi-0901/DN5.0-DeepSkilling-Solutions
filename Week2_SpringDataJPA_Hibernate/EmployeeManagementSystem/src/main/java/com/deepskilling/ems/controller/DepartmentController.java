package com.deepskilling.ems.controller;

import com.deepskilling.ems.model.Department;
import com.deepskilling.ems.service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }

    @GetMapping public List<Department> all() { return service.findAll(); }
    @GetMapping("/{id}") public ResponseEntity<Department> one(@PathVariable Long id) {
        Department d = service.findById(id);
        return d == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(d);
    }
    @PostMapping public Department create(@RequestBody Department d) { return service.save(d); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
