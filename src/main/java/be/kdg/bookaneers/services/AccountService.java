package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Account;
import be.kdg.bookaneers.dto.AccountDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.repositories.AccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@Slf4j
public class AccountService {
    private final AccountRepository repo;
    private final MapperService mapperService;

    public AccountService(AccountRepository repo, MapperService mapperService) {
        this.repo = repo;
        this.mapperService = mapperService;
    }


    public AccountDto logIntoAccount(String name, String password) throws NotFoundException, BadRequestException {
        return repo.findAccountByNameIgnoreCase(name).map(account -> authenticateAccount(account, password))
                .orElseThrow(() -> new NotFoundException("unable to find account with name " + name));
    }

    private AccountDto authenticateAccount(Account account, String password) throws BadRequestException {
        if (!account.getPassword().equals(password)) throw new BadRequestException(password + ": wrong password");
        return mapperService.mapToAccountDto(account);
    }
}
