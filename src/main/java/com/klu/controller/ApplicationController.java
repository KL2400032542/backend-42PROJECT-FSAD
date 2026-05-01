package com.klu.controller;

import com.klu.model.Application;
import com.klu.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepository;

    @GetMapping
    public List<Application> getAll() { 
        return applicationRepository.findAll(); 
    }

    @PostMapping
    public Application create(@RequestBody Application app) { 
        return applicationRepository.save(app); 
    }

    @PutMapping("/{id}")
    public Application update(@PathVariable Long id, @RequestBody Application app) {
        app.setId(id); 
        return applicationRepository.save(app);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { 
        applicationRepository.deleteById(id); 
    }
}