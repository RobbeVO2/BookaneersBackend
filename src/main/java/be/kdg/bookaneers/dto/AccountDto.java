package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.enums.UserRole;

public record AccountDto(String name, UserRole role) {
}
