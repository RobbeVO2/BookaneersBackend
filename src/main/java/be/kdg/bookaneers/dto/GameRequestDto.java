package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.enums.GameType;

import java.util.UUID;

public record GameRequestDto(UUID textId, GameType gameType, int playerCount) {
}
