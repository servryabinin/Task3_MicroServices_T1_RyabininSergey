package ru.example.micro.creditprocessing.service;

import org.springframework.stereotype.Service;
import ru.example.micro.creditprocessing.model.ProductRegistry;
import ru.example.micro.creditprocessing.repository.ProductRegistryRepository;

import java.util.List;

@Service
public class ProductRegistryService {
    private final ProductRegistryRepository repository;

    public ProductRegistryService(ProductRegistryRepository repository) {
        this.repository = repository;
    }

    public List<ProductRegistry> getAll() { return repository.findAll(); }

    public ProductRegistry getById(Long id) { return repository.findById(id).orElse(null); }

    public ProductRegistry save(ProductRegistry registry) { return repository.save(registry); }

    public void delete(Long id) { repository.deleteById(id); }
}
