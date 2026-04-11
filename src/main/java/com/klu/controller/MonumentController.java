package com.klu.controller;

import com.klu.entity.Monument;
import com.klu.repository.MonumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/monuments")
@CrossOrigin("*")
public class MonumentController {

    @Autowired
    private MonumentRepository repo;

    @PostMapping
    public Monument add(@RequestBody Monument m) {
        m.setStatus("PENDING");
        return repo.save(m);
    }

    @GetMapping("/pending")
    public List<Monument> pending() {
        return repo.findByStatus("PENDING");
    }

    @PutMapping("/approve/{id}")
    public Monument approve(@PathVariable Long id) {
        Monument m = repo.findById(id).get();
        m.setStatus("APPROVED");
        return repo.save(m);
    }

    @GetMapping("/approved")
    public List<Monument> approved() {
        return repo.findByStatus("APPROVED");
    }
    @GetMapping
    public List<Monument> getAll() {
        return repo.findAll();
    }
}