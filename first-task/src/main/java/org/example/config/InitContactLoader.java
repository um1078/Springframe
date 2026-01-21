package org.example.config;

import com.example.contacts.model.Contact;
import com.example.contacts.service.ContactService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Component
@Profile("init")
public class InitContactLoader {

    @Value("${contacts.init-file}")
    private String initFile;

    private final ContactService contactService;

    public InitContactLoader(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostConstruct
    public void loadContacts() throws Exception {
        List<Contact> loadedContacts = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream(initFile)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    loadedContacts.add(new Contact(parts[0], parts[1], parts[2]));
                }
            }
        }
        contactService.loadFromFile(loadedContacts);
    }
}
