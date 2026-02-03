package com.flipkart.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flipkart.user.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {

}
