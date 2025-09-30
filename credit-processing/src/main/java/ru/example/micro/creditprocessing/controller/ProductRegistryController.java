package ru.example.micro.creditprocessing.controller;

import org.springframework.web.bind.annotation.*;
import ru.example.micro.creditprocessing.model.ProductRegistry;
import ru.example.micro.creditprocessing.service.ProductRegistryService;

import java.util.List;

@RestController
@RequestMapping("/api/product-registries")
public class ProductRegistryController {
    private final ProductRegistryService service;

    public ProductRegistryController(ProductRegistryService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductRegistry> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ProductRegistry getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public ProductRegistry create(@RequestBody ProductRegistry registry) { return service.save(registry); }

    @PutMapping("/{id}")
    public ProductRegistry update(@PathVariable Long id, @RequestBody ProductRegistry registry) {
        registry.setId(id);
        return service.save(registry);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
