package com.example.test_api_project.reactProject.repository;

import com.example.test_api_project.reactProject.entity.Employee;
import com.example.test_api_project.reactProject.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;


@Repository
public interface TODORepo extends JpaRepository<Todo, Long> {
}
