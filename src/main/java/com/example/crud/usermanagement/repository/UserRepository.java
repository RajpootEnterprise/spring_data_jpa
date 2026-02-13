package com.example.crud.usermanagement.repository;

import com.example.crud.usermanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {

}
