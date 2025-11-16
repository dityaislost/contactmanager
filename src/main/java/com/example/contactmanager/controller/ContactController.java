package com.example.contactmanager.controller;

import com.example.contactmanager.entity.Contact;
import com.example.contactmanager.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @PostMapping
    public Contact create(@Valid @RequestBody Contact contact) {
        return service.create(contact);
    }

    @GetMapping
    public List<Contact> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Contact get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @Valid @RequestBody Contact contact) {
        return service.update(id, contact);
    }
}
