package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.GameType;

import java.util.List;

public record GameDto(
        TextDataDto text,
        List<TeamDto> teams,
        String code,
        GameType type
) {
}
