package ru.example.micro.clientprocessing.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.example.micro.clientprocessing.model.Product;
import ru.example.micro.clientprocessing.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Получить все продукты
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    // Получить продукт по ID
    @GetMapping("/{id}")
    public Product getById(@PathVariable("id") Long id) {
        return service.getById(id);
    }

    // Создать новый продукт
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.save(product);
    }

    // Обновить продукт
    @PutMapping("/{id}")
    public Product update(@PathVariable("id") Long id, @RequestBody Product product) {
        product.setId(id);
        return service.save(product);
    }

    // Удалить продукт
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }

    // Обработка ошибок уникальности или некорректного запроса
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleException(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
