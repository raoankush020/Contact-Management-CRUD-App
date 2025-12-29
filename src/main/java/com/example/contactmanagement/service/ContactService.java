package com.example.contactmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.contactmanagement.entity.Contact;
import com.example.contactmanagement.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repository;

    // CREATE
    public Contact addContact(Contact contact) {
        return repository.save(contact);
    }

    // READ
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    // UPDATE
    public Contact updateContact(Long id, Contact contact) {
        Contact existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(contact.getName());
            existing.setPhoneNumber(contact.getPhoneNumber());
            return repository.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteContact(Long id) {
        repository.deleteById(id);
    }
}
