package com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.controller;

import com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.model.Employee;
import com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.model.Position;
import com.attraction.hn_ks24_cntt2_dangthanhbinh_003.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class EmployeeController {

    private static final int PAGE_SIZE = 5;
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @ModelAttribute("positions")
    public Position[] positions() {
        return Position.values();
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/employees";
    }

    @GetMapping("/employees")
    public String listEmployees(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "sortField", defaultValue = "fullName") String sortField,
            @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model) {

        Page<Employee> employeePage = employeeService.findEmployees(keyword, page - 1, PAGE_SIZE, sortField, sortDir);
        int totalPages = Math.max(employeePage.getTotalPages(), 1);

        model.addAttribute("employees", employeePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalItems", employeePage.getTotalElements());
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", "asc".equalsIgnoreCase(sortDir) ? "desc" : "asc");
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageSize", PAGE_SIZE);

        return "employees/list";
    }

    @GetMapping("/employees/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("formAction", "/employees");
        model.addAttribute("page", 1);
        model.addAttribute("sortField", "fullName");
        model.addAttribute("sortDir", "asc");
        model.addAttribute("keyword", null);
        return "employees/form";
    }

    @PostMapping("/employees")
    public String createEmployee(
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult bindingResult,
            Model model) {

        if (employeeService.isEmailDuplicate(employee.getEmail(), null)) {
            bindingResult.rejectValue("email", "duplicate", "Email already exists.");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/employees");
            model.addAttribute("page", 1);
            model.addAttribute("sortField", "fullName");
            model.addAttribute("sortDir", "asc");
            model.addAttribute("keyword", null);
            return "employees/form";
        }

        employeeService.save(employee);
        return "redirect:/employees";
    }

    @GetMapping("/employees/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model,
                               @RequestParam(value = "page", defaultValue = "1") int page,
                               @RequestParam(value = "sortField", defaultValue = "fullName") String sortField,
                               @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
                               @RequestParam(value = "keyword", required = false) String keyword) {
        Employee employee = employeeService.getEmployee(id);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found");
        }
        model.addAttribute("employee", employee);
        model.addAttribute("formAction", "/employees/" + id);
        model.addAttribute("page", page);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("keyword", keyword);
        return "employees/form";
    }

    @PostMapping("/employees/{id}")
    public String updateEmployee(
            @PathVariable Long id,
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult bindingResult,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "sortField", defaultValue = "fullName") String sortField,
            @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model) {

        if (employeeService.isEmailDuplicate(employee.getEmail(), id)) {
            bindingResult.rejectValue("email", "duplicate", "Email already exists.");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/employees/" + id);
            model.addAttribute("page", page);
            model.addAttribute("sortField", sortField);
            model.addAttribute("sortDir", sortDir);
            model.addAttribute("keyword", keyword);
            return "employees/form";
        }

        employee.setId(id);
        employeeService.save(employee);
        return buildRedirect(page, sortField, sortDir, keyword);
    }

    @PostMapping("/employees/{id}/delete")
    public String deleteEmployee(
            @PathVariable Long id,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "sortField", defaultValue = "fullName") String sortField,
            @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir,
            @RequestParam(value = "keyword", required = false) String keyword) {

        employeeService.deleteById(id);
        return buildRedirect(page, sortField, sortDir, keyword);
    }

    private String buildRedirect(int page, String sortField, String sortDir, String keyword) {
        StringBuilder redirect = new StringBuilder("redirect:/employees?page=")
                .append(page)
                .append("&sortField=")
                .append(sortField)
                .append("&sortDir=")
                .append(sortDir);
        if (keyword != null && !keyword.trim().isEmpty()) {
            redirect.append("&keyword=").append(keyword.trim());
        }
        return redirect.toString();
    }
}

