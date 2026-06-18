package com.eventease.EventEase.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.eventease.EventEase.domain.Registration;
import com.eventease.EventEase.dto.RegistrationRequestDTO;
import com.eventease.EventEase.dto.RegistrationResponseDTO;
import com.eventease.EventEase.mapper.RegistrationMapper;
import com.eventease.EventEase.service.RegistrationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/registration")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<RegistrationResponseDTO> registerUser(
            @Valid @RequestBody RegistrationRequestDTO requestDTO) {

        Registration registration = registrationService.registerUser(
                requestDTO.getUserId(),
                requestDTO.getEventId());

        RegistrationResponseDTO response = RegistrationMapper.toDTO(registration);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<RegistrationResponseDTO>> getRegistrationsByEvent(
            @PathVariable Long eventId) {

        List<RegistrationResponseDTO> response = registrationService.getRegistrationsByEvent(eventId)
                .stream()
                .map(RegistrationMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }
}
