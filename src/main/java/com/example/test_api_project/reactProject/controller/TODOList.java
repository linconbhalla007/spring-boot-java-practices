package com.example.test_api_project.reactProject.controller;

import com.example.test_api_project.reactProject.entity.Employee;
import com.example.test_api_project.reactProject.entity.Todo;
import com.example.test_api_project.reactProject.repository.EmployeeRepo;
import com.example.test_api_project.reactProject.repository.TODORepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class TODOList {
    private final TODORepo todoRepo;

    @Autowired
    public TODOList(TODORepo todoRepo) {
        this.todoRepo = todoRepo;
    }

    @PostMapping("/toDO")
    public Todo createEmployee(@RequestBody Todo todo) {
        return todoRepo.save(todo);
    }

    @GetMapping("/toDO")
    public List<Todo> GetData() {
        List<Todo> getAllData = todoRepo.findAll();
        return getAllData;
    }

    @PutMapping("/toDO/{id}")
    public ResponseEntity<Todo> updateData(@PathVariable Long id , @RequestBody Todo updatedTodo) {
        Optional<Todo> todoOptional = todoRepo.findById(id);

        if (todoOptional.isPresent()) {
            Todo existingTodo = todoOptional.get();
            // Update fields of existingTodo with the values from updatedTodo
            existingTodo.description =updatedTodo.description;
            existingTodo.text=updatedTodo.text;
            existingTodo.uid=updatedTodo.uid;
            existingTodo.isPending=updatedTodo.isPending;
            Todo savedTodo = todoRepo.save(existingTodo);
            return new ResponseEntity<>(savedTodo, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/toDO/{id}")
    public ResponseEntity<String> GetData(@PathVariable Long id) {
        try {
            todoRepo.deleteById(id);
            return new ResponseEntity<>("Todo deleted successfully", HttpStatus.OK);
        } catch (EmptyResultDataAccessException e) {
            // Handle the case where the Todo with the given ID doesn't exist
            return new ResponseEntity<>("Todo not found", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            // Handle other exceptions
            return new ResponseEntity<>("An error occurred", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/toDO/multiple")
    public ResponseEntity<String> deleteItems(@RequestParam List<Long> ids) {
        if (ids.isEmpty()) {
            return new ResponseEntity<>("No item IDs provided for deletion.", HttpStatus.BAD_REQUEST);
        }
        for (Long id : ids) {
            todoRepo.deleteById(id);
        }
        return new ResponseEntity<>("Items deleted successfully.", HttpStatus.OK);
    }


}
