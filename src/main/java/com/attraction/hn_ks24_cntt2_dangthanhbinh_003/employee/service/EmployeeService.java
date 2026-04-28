package com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.service;

import com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.model.Employee;
import com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class EmployeeService {

    private static final Set<String> SORTABLE_FIELDS = Set.of("fullName", "salary", "hireDate");
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Page<Employee> findEmployees(String keyword, int page, int size, String sortField, String sortDir) {
        String resolvedSortField = SORTABLE_FIELDS.contains(sortField) ? sortField : "fullName";
        Sort sort = "desc".equalsIgnoreCase(sortDir)
                ? Sort.by(resolvedSortField).descending()
                : Sort.by(resolvedSortField).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        if (keyword == null || keyword.trim().isEmpty()) {
            return employeeRepository.findAll(pageable);
        }
        return employeeRepository.search(keyword.trim(), pageable);
    }

    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }

    public boolean isEmailDuplicate(String email, Long currentId) {
        if (email == null) {
            return false;
        }
        if (currentId == null) {
            return employeeRepository.existsByEmail(email);
        }
        return employeeRepository.existsByEmailAndIdNot(email, currentId);
    }
}

