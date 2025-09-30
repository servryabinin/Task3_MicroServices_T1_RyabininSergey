package ru.example.micro.accountprocessing.controller;

import org.springframework.web.bind.annotation.*;
import ru.example.micro.accountprocessing.model.Card;
import ru.example.micro.accountprocessing.service.CardService;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {
    private final CardService service;

    public CardController(CardService service) {
        this.service = service;
    }

    @GetMapping
    public List<Card> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Card getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Card create(@RequestBody Card card) {
        return service.save(card);
    }

    @PutMapping("/{id}")
    public Card update(@PathVariable Long id, @RequestBody Card card) {
        card.setId(id);
        return service.save(card);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
