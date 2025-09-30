package ru.example.micro.clientprocessing.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.example.micro.clientprocessing.DTO.ClientRegistrationRequest;
import ru.example.micro.clientprocessing.DTO.ClientRegistrationRequest;
import ru.example.micro.clientprocessing.model.Client;
import ru.example.micro.clientprocessing.model.User;
import ru.example.micro.clientprocessing.service.BlackListService;
import ru.example.micro.clientprocessing.service.ClientService;
import ru.example.micro.clientprocessing.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;
    private final UserService userService;
    private final BlackListService blackListService;
    public ClientController(ClientService clientService, UserService userService, BlackListService blackListService) {
        this.clientService = clientService;
        this.userService = userService;
        this.blackListService = blackListService;
    }

    // --- CRUD Клиентов ---

    @GetMapping
    public List<Client> getAll() {
        return clientService.getAll();
    }

    @GetMapping("/{id}")
    public Client getById(@PathVariable Long id) {
        return clientService.getById(id);
    }

    @PostMapping
    public Client create(@RequestBody Client client) {
        return clientService.save(client);
    }

    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody Client client) {
        client.setId(id);
        return clientService.save(client);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clientService.delete(id);
    }

    // --- Регистрация клиента с проверкой черного списка ---

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody ClientRegistrationRequest request) {
        // Проверка черного списка
        if (blackListService.isBlocked(request.getDocumentId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Client " + request.getDocumentId() + " is in the black list");
        }

        // 1. Создание User
        User user = new User();
        user.setLogin(request.getLogin());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        userService.save(user);

        // 2. Сохранение клиента с привязанным userId
        Client client = new Client();
        client.setFirstName(request.getFirstName());
        client.setLastName(request.getLastName());
        client.setDocumentId(request.getDocumentId());
        client.setUserId(user.getId());

        // Генерация clientId, если нужно
        client.setClientId(generateClientId());

        clientService.save(client);

        return ResponseEntity.ok(user);
    }

    // Пример генерации clientId
    private String generateClientId() {
        // например, 12 цифр
        return "77" + System.currentTimeMillis() % 10000000000L;
    }

}
