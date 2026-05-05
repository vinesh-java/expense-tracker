package com.vinesh.expense_tracker.controller;



import com.vinesh.expense_tracker.entity.Transaction;
import com.vinesh.expense_tracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping("/add")
    public Transaction add(@RequestBody Transaction t) {
        return service.save(t);
    }

    @GetMapping("/all")
    public List<Transaction> getAll() {
        return service.getAll();
    }
}
