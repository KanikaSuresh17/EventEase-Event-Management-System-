package com.eventease.EventEase.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eventease.EventEase.domain.User;
import com.eventease.EventEase.repository.UserRepository;
import com.eventease.EventEase.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {

        return userRepository.save(user);
    }
}