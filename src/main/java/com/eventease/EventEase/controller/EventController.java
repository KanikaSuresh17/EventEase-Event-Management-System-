package com.eventease.EventEase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.eventease.EventEase.domain.Event;
import com.eventease.EventEase.dto.EventRequestDTO;
import com.eventease.EventEase.dto.EventResponseDTO;
import com.eventease.EventEase.mapper.EventMapper;
import com.eventease.EventEase.service.EventService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/event")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public ResponseEntity<EventResponseDTO> createEvent(
            @Valid @RequestBody EventRequestDTO eventRequestDTO) {

        Event event = EventMapper.toEntity(eventRequestDTO);

        Event savedEvent = eventService.createEvent(event);

        EventResponseDTO response = EventMapper.toDTO(savedEvent);

        return ResponseEntity.ok(response);
    }
}