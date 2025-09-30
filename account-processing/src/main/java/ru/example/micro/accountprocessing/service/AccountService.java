package ru.example.micro.accountprocessing.service;

import org.springframework.stereotype.Service;
import ru.example.micro.accountprocessing.model.Account;
import ru.example.micro.accountprocessing.repository.AccountRepository;

import java.util.List;

@Service
public class AccountService {
    private final AccountRepository repository;

    public AccountService(AccountRepository repository) { this.repository = repository; }

    public List<Account> getAll() { return repository.findAll(); }

    public Account getById(Long id) { return repository.findById(id).orElse(null); }

    public Account save(Account account) { return repository.save(account); }

    public void delete(Long id) { repository.deleteById(id); }
}
