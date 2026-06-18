package com.eventease.EventEase.service;

import java.util.List;

import com.eventease.EventEase.domain.Registration;

public interface RegistrationService {

    Registration registerUser(Long userId, Long eventId);

    List<Registration> getRegistrationsByEvent(Long eventId);
}