package com.eventease.EventEase.serviceimpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eventease.EventEase.domain.Event;
import com.eventease.EventEase.domain.Registration;
import com.eventease.EventEase.domain.User;
import com.eventease.EventEase.exception.ResourceNotFoundException;
import com.eventease.EventEase.repository.EventRepository;
import com.eventease.EventEase.repository.RegistrationRepository;
import com.eventease.EventEase.repository.UserRepository;
import com.eventease.EventEase.service.RegistrationService;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    @Override
    public Registration registerUser(Long userId, Long eventId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        Registration registration = new Registration();

        registration.setUser(user);
        registration.setEvent(event);
        registration.setRegistrationDate(LocalDate.now());

        return registrationRepository.save(registration);
    }

    @Override
    public List<Registration> getRegistrationsByEvent(Long eventId) {

        return registrationRepository.findByEventId(eventId);
    }
}