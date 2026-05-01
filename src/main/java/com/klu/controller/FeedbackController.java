package com.klu.controller;

import com.klu.model.Feedback;
import com.klu.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @GetMapping
    public List<Feedback> getAll() { return feedbackRepository.findAll(); }

    @PostMapping
    public Feedback create(@RequestBody Feedback feedback) { return feedbackRepository.save(feedback); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { feedbackRepository.deleteById(id); }
}