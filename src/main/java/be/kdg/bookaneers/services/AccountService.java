package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Account;
import be.kdg.bookaneers.dto.AccountDto;
import be.kdg.bookaneers.dto.RegisterAccountDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.repositories.AccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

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

    public AccountDto registerAccount(RegisterAccountDto accountDto) {
        var optAccount = repo.findAccountByNameIgnoreCase(accountDto.name());
        if (optAccount.isEmpty()) {
            var account = new Account();
            account.setPassword(accountDto.password());
            account.setName(accountDto.name());
            account.setRole(accountDto.role());
            return mapperService.mapToAccountDto(repo.save(account));
        }
        return changeRoleAccount(accountDto, optAccount.get());
    }

    private AccountDto changeRoleAccount(RegisterAccountDto accountDto, Account account) {
        if (account.getRole().equals(accountDto.role())) throw new BadRequestException("account for " + accountDto.name() + " already exists");
        if (!account.getPassword().equals(accountDto.password())) throw new BadRequestException("unable to pro-/demote account: wrong password: " + accountDto.password());
        account.setRole(accountDto.role());
        return mapperService.mapToAccountDto(repo.save(account));
    }

    public AccountDto restorePassword(String name, String password) {
        return repo.findAccountByNameIgnoreCase(name)
                .map(account -> {
                    account.setPassword(password);
                    return mapperService.mapToAccountDto(repo.save(account));
                }).orElseThrow(() -> new NotFoundException("account with name " + name + " not found"));
    }
}
