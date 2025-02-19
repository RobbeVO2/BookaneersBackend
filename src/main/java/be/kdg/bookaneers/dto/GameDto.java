package be.kdg.bookaneers.dto;

import java.util.List;

public record GameDto(
        TextDataDto text,
        List<TeamDto> teams,
        String code
) {
}
