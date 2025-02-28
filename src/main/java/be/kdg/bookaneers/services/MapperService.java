package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Account;
import be.kdg.bookaneers.domain.Game;
import be.kdg.bookaneers.domain.Team;
import be.kdg.bookaneers.domain.Text;
import be.kdg.bookaneers.dto.AccountDto;
import be.kdg.bookaneers.dto.GameDto;
import be.kdg.bookaneers.dto.TeamDto;
import be.kdg.bookaneers.dto.TextDataDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MapperService {
    public TextDataDto mapToTextDto(Text text) {
        return new TextDataDto(text.getTitle(), text.getContent());
    }

    public List<TeamDto> mapToTeamDtos(List<Team> teams) {
        var result = new ArrayList<TeamDto>();
        teams.forEach(team -> result.add(new TeamDto(team.getRole(), team.getScore(), team.getPlayerCount())));
        return result;
    }

    public GameDto mapToGameDto(Game game) {
        return new GameDto(mapToTextDto(game.getText()), mapToTeamDtos(game.getTeams()), game.getCode(), game.getType());
    }

    public AccountDto mapToAccountDto(Account account) {
        return new AccountDto(account.getName(), account.getRole());
    }
}
