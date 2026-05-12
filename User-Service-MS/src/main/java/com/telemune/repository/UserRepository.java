package com.telemune.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telemune.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}