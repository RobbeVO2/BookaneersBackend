package be.kdg.bookaneers.dto;

import java.util.UUID;

public record TextDto(String title, String content, UUID id) {
}
