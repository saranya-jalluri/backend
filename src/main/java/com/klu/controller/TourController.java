package com.klu.controller;

import com.klu.entity.Tour;
import com.klu.repository.TourRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tours")
@CrossOrigin("*")
public class TourController {

    @Autowired
    private TourRepository repo;

    @GetMapping
    public List<Tour> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Tour add(@RequestBody Tour t) {
        return repo.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}