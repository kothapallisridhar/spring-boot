package com.sri.web.controller;

import com.sri.web.dto.EmployeeDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping(path = "/employees")
public class EmployeeController {

    @RequestMapping(method = RequestMethod.GET, path = "/hello")
    public String sayWelcome() {
        return "welcome";
    }

    @GetMapping(path = "/{employeeId}")
    public EmployeeDTO getEmployeeById(@PathVariable Long employeeId) {
        return new EmployeeDTO(employeeId, "Sridhar", "sri@sri.com", 38, LocalDate.of(2012, 1, 9), true );
    }

    @GetMapping
    public String getAllEmployees(@RequestParam(required = false) Integer age,
                                  @RequestParam(required = false) String name) {
        return "Hi " + name + ", you are " + age + " years old";
    }

    @PostMapping
    public EmployeeDTO createNewEmployee(@RequestBody EmployeeDTO inputEmployee) {
        inputEmployee.setId(100L);
        inputEmployee.setDateOfJoining(LocalDate.of(2015, 01, 15));
        return inputEmployee;
    }

    @PutMapping
    public String updateEmployee() {
        return "Hello from PUT: updated employee";
    }
}
