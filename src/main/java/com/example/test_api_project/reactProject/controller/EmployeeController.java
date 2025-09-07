package com.example.test_api_project.reactProject.controller;

import com.example.test_api_project.reactProject.entity.Employee;
import com.example.test_api_project.reactProject.entity.Todo;
import com.example.test_api_project.reactProject.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {
    private final EmployeeRepo employeeRepository;

    @GetMapping("/check")
    public String getTestValue(){
        return "This is our First API.....";
    }

    @Autowired
    public EmployeeController(EmployeeRepo employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/employees")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<String> GetData(@PathVariable Long id) {
        try {
            employeeRepository.deleteById(id);
            return new ResponseEntity<>("Employee deleted successfully", HttpStatus.OK);
        } catch (EmptyResultDataAccessException e) {
            // Handle the case where the Todo with the given ID doesn't exist
            return new ResponseEntity<>("Employee not found", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            // Handle other exceptions
            return new ResponseEntity<>("An error occurred", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/employee/{id}")
    public ResponseEntity<Employee> updateData(@PathVariable Long id , @RequestBody Employee updatedTodo) {
        Optional<Employee> todoOptional = employeeRepository.findById(id);
        if (todoOptional.isPresent()) {
            Employee existingemployee = todoOptional.get();
            // Update fields of existingTodo with the values from updatedTodo
            existingemployee.age =updatedTodo.age;
            existingemployee.name=updatedTodo.name;
            existingemployee.department=updatedTodo.department;
            existingemployee.position=updatedTodo.position;
            Employee savedTodo = employeeRepository.save(existingemployee);
            return new ResponseEntity<>(savedTodo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/employee")
    public List<Employee> GetData() {
        List<Employee> getAllData = employeeRepository.findAll();
        return getAllData;
    }

    @DeleteMapping("/employee/multiple")
    public ResponseEntity<String> deleteItems(@RequestParam List<Long> ids) {
        if (ids.isEmpty()) {
            return new ResponseEntity<>("No item IDs provided for deletion.", HttpStatus.BAD_REQUEST);
        }
        for (Long id : ids) {
            employeeRepository.deleteById(id);
        }
        return new ResponseEntity<>("Items deleted successfully.", HttpStatus.OK);
    }

}
