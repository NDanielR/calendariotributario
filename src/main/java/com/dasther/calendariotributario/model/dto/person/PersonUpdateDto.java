package com.dasther.calendariotributario.model.dto.person;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PersonUpdateDto(
        @NotNull 
        @Positive 
        Long idCard,
        
        @NotBlank 
        @Size(max = 255) 
        String name,
        
        @Size(max = 255) 
        String userNameDian,
        
        String passwordDian,
        
        @Size(max = 255) 
        String userNameTownHall,
        
        String passwordTownHall) implements PersonIdentificable {

    /*@Override
    public String toString() {
        return "PersonUpdateDto[idCard=" + idCard + ", credentials=REDACTED]";
    }*/
}
