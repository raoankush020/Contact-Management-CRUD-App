package com.example.contactmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.contactmanagement.entity.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
}
