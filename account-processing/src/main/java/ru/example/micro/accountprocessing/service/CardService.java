package ru.example.micro.accountprocessing.service;

import org.springframework.stereotype.Service;
import ru.example.micro.accountprocessing.model.Card;
import ru.example.micro.accountprocessing.repository.CardRepository;

import java.util.List;

@Service
public class CardService {
    private final CardRepository repository;

    public CardService(CardRepository repository) {
        this.repository = repository;
    }

    public List<Card> getAll() {
        return repository.findAll();
    }

    public Card getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Card save(Card card) {
        return repository.save(card);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
