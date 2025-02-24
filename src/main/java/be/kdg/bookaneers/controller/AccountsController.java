package be.kdg.bookaneers.controller;

import be.kdg.bookaneers.dto.AccountDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.services.AccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/api/accounts")
@Slf4j
public class AccountsController {
    private final AccountService service;

    public AccountsController(AccountService service) {
        this.service = service;
    }

    @GetMapping("/{name}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable String name, @RequestParam String password) {
        try {
            return ResponseEntity.ok(service.logIntoAccount(name, password));
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (BadRequestException e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
