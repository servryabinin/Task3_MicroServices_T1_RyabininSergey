package ru.example.micro.creditprocessing.controller;

import org.springframework.web.bind.annotation.*;
import ru.example.micro.creditprocessing.model.PaymentRegistry;
import ru.example.micro.creditprocessing.service.PaymentRegistryService;

import java.util.List;

@RestController
@RequestMapping("/api/payment-registries")
public class PaymentRegistryController {
    private final PaymentRegistryService service;

    public PaymentRegistryController(PaymentRegistryService service) {
        this.service = service;
    }

    @GetMapping
    public List<PaymentRegistry> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public PaymentRegistry getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public PaymentRegistry create(@RequestBody PaymentRegistry payment) { return service.save(payment); }

    @PutMapping("/{id}")
    public PaymentRegistry update(@PathVariable Long id, @RequestBody PaymentRegistry payment) {
        payment.setId(id);
        return service.save(payment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
