package com.eventease.EventEase.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventease.EventEase.domain.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}