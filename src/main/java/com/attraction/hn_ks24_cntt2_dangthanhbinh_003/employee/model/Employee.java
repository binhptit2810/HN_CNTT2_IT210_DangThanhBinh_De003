package com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Họ và tên là bắt buộc.")
    @Size(min = 5, max = 100, message = "Họ và tên phải từ 5 đến 100 ký tự.")
    @Pattern(regexp = "^[^0-9]*$", message = "Họ và tên không được chứa số.")
    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @NotNull(message = "Chức vụ là bắt buộc.")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Position position;

    @NotNull(message = "Lương là bắt buộc.")
    @DecimalMin(value = "3.0", message = "Lương phải tối thiểu là 3.0.")
    @DecimalMax(value = "100.0", message = "Lương tối đa là 100.0.")
    @Column(nullable = false)
    private Double salary;

    @NotNull(message = "Ngày tuyển dụng là bắt buộc.")
    @PastOrPresent(message = "Ngày tuyển dụng không được ở tương lai.")
    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @NotBlank(message = "Email là bắt buộc.")
    @Email(message = "Định dạng email không hợp lệ.")
    @Column(nullable = false, unique = true, length = 120)
    private String email;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}