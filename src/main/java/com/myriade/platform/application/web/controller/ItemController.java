package com.myriade.platform.application.web.controller;

import com.myriade.platform.application.modeles.Item;
import com.myriade.platform.application.repositories.ItemRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {
    private ItemRepository repository;

    public ItemController(ItemRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Item> getAll()
        {
        return repository.findAll();
        }

        @PostMapping
    public Item create(@RequestBody Item item) {
        return repository.save(item);
    }

    @GetMapping("/{id}")
    public Item getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
