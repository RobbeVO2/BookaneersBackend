package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.enums.UserRole;

public record RegisterAccountDto(String name, String password, UserRole role) {
}
