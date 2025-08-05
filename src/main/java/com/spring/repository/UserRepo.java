package com.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.dao.User;

public interface UserRepo extends JpaRepository<User, Integer>{

}
