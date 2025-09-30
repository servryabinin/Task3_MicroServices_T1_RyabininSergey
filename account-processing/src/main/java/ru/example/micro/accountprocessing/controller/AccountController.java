package ru.example.micro.accountprocessing.controller;

import org.springframework.web.bind.annotation.*;
import ru.example.micro.accountprocessing.model.Account;
import ru.example.micro.accountprocessing.service.AccountService;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service) { this.service = service; }

    @GetMapping
    public List<Account> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Account getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public Account create(@RequestBody Account account) { return service.save(account); }

    @PutMapping("/{id}")
    public Account update(@PathVariable Long id, @RequestBody Account account) {
        account.setId(id);
        return service.save(account);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
