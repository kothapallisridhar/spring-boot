package com.sri.web.controller;

import com.sri.web.dto.EmployeeDTO;
import com.sri.web.entities.EmployeeEntity;
import com.sri.web.repositories.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @RequestMapping(method = RequestMethod.GET, path = "/hello")
    public String sayWelcome() {
        return "welcome";
    }

    @GetMapping(path = "/{employeeId}")
    public EmployeeEntity getEmployeeById(@PathVariable Long employeeId) {
        //return new EmployeeDTO(employeeId, "Sridhar", "sri@sri.com", 38, LocalDate.of(2012, 1, 9), true );
        return employeeRepository.findById(employeeId).orElse(null);
    }

    @GetMapping
    public List<EmployeeEntity> getAllEmployees(@RequestParam(required = false) Integer age,
                                                @RequestParam(required = false) String name) {
        //return "Hi " + name + ", you are " + age + " years old";
        return employeeRepository.findAll();
    }

    @PostMapping
    public EmployeeEntity createNewEmployee(@RequestBody EmployeeEntity inputEmployee) {
        return employeeRepository.save(inputEmployee);
    }

    @PutMapping
    public String updateEmployee() {
        return "Hello from PUT: updated employee";
    }
}
