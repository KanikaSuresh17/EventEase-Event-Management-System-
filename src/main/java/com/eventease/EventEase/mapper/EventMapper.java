package com.eventease.EventEase.mapper;

import java.time.LocalDate;

import com.eventease.EventEase.domain.Event;
import com.eventease.EventEase.dto.EventRequestDTO;
import com.eventease.EventEase.dto.EventResponseDTO;

public class EventMapper {

    public static Event toEntity(EventRequestDTO dto) {

        Event event = new Event();

        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDate(LocalDate.parse(dto.getDate()));
        event.setLocation(dto.getLocation());

        return event;
    }

    public static EventResponseDTO toDTO(Event event) {

        EventResponseDTO dto = new EventResponseDTO();

        dto.setId(event.getId());
        dto.setTitle(event.getTitle());
        dto.setDescription(event.getDescription());
        dto.setDate(event.getDate().toString());
        dto.setLocation(event.getLocation());

        return dto;
    }
}
