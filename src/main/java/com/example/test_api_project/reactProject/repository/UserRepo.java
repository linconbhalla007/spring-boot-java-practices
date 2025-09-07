package com.example.test_api_project.reactProject.repository;

import com.example.test_api_project.reactProject.entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserData, Long> {
    UserData findByEmail(String email);
}
