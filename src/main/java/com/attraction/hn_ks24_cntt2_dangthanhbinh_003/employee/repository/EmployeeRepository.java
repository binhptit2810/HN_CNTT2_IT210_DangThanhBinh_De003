package com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.repository;

import com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, Long id);

    @Query("select e from Employee e " +
            "where lower(e.fullName) like lower(concat('%', :keyword, '%')) " +
            "or lower(e.position) like lower(concat('%', :keyword, '%'))")
    Page<Employee> search(@Param("keyword") String keyword, Pageable pageable);
}

