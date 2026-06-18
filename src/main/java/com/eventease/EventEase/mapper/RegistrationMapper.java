package com.eventease.EventEase.mapper;

import com.eventease.EventEase.domain.Registration;
import com.eventease.EventEase.dto.RegistrationResponseDTO;

public class RegistrationMapper {

    public static RegistrationResponseDTO toDTO(Registration registration) {

        RegistrationResponseDTO dto = new RegistrationResponseDTO();

        dto.setId(registration.getId());
        dto.setUserName(registration.getUser().getName());
        dto.setEventTitle(registration.getEvent().getTitle());
        dto.setRegistrationDate(registration.getRegistrationDate().toString());

        return dto;
    }

}
