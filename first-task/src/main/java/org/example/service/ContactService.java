package org.example.service;

import com.example.contacts.model.Contact;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public void add(Contact contact) {
        contacts.put(contact.getEmail(), contact);
    }

    public void delete(String email) {
        contacts.remove(email);
    }

    public List<Contact> getAll() {
        return new ArrayList<>(contacts.values());
    }

    public void clear() {
        contacts.clear();
    }

    public void loadFromFile(List<Contact> loadedContacts) {
        for (Contact contact : loadedContacts) {
            add(contact);
        }
    }

    public void saveToFile(String path) throws Exception {
        try (var writer = new java.io.FileWriter(path)) {
            for (Contact contact : contacts.values()) {
                writer.write(contact.getFullName() + ";" + contact.getPhoneNumber() + ";" + contact.getEmail() + "\n");
            }
        }
    }
}
