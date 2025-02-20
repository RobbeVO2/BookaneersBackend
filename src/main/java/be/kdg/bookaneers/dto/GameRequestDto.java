package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.GameType;

import java.util.UUID;

public record GameRequestDto(UUID textId, GameType gameType) {
}
