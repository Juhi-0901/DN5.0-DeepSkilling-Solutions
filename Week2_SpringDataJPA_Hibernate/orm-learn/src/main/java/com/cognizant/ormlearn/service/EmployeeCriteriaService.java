package com.cognizant.ormlearn.service;

import com.cognizant.ormlearn.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/** Handson 3: Criteria Query - build dynamic predicates at runtime. */
@Service
public class EmployeeCriteriaService {

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Employee> findDynamic(String name, Boolean permanent, Double minSalary) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employee> q = cb.createQuery(Employee.class);
        Root<Employee> emp = q.from(Employee.class);
        List<Predicate> where = new ArrayList<>();
        if (name != null)      where.add(cb.like(emp.get("name"), "%" + name + "%"));
        if (permanent != null) where.add(cb.equal(emp.get("permanent"), permanent));
        if (minSalary != null) where.add(cb.greaterThanOrEqualTo(emp.get("salary"), minSalary));
        q.select(emp).where(where.toArray(new Predicate[0]));
        TypedQuery<Employee> typed = em.createQuery(q);
        return typed.getResultList();
    }
}
