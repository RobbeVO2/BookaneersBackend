package be.kdg.bookaneers.dto;

import java.util.List;

public record GameDto(
        TextDto text,
        List<TeamDto> teams,
        String code
) {
}
