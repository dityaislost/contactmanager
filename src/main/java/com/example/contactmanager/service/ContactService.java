package com.example.contactmanager.service;

import com.example.contactmanager.entity.Contact;
import com.example.contactmanager.repository.ContactRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository repo;

    public ContactService(ContactRepository repo) {
        this.repo = repo;
    }

    public Contact create(Contact c) {
        if (repo.existsByEmail(c.getEmail())) {
            throw new DataIntegrityViolationException("Email already exists");
        }
        return repo.save(c);
    }

    public List<Contact> list() {
        return repo.findAll();
    }

    public Contact get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Contact not found"));
    }
    public Contact update(Long id, Contact newData) {
        Contact existing = get(id);

        // Check email uniqueness if changed
        if (!existing.getEmail().equals(newData.getEmail())
                && repo.existsByEmail(newData.getEmail())) {
            throw new DataIntegrityViolationException("Email already exists");
        }
        existing.setName(newData.getName());
        existing.setEmail(newData.getEmail());
        existing.setPhone(newData.getPhone());

        return repo.save(existing);
    }
}
