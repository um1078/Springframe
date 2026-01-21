package org.example.console;

import com.example.contacts.model.Contact;
import com.example.contacts.service.ContactService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleRunner implements CommandLineRunner {

    private final ContactService contactService;

    @Value("${contacts.save-file}")
    private String saveFile;

    public ConsoleRunner(ContactService contactService) {
        this.contactService = contactService;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в приложение 'Контакты'!");

        while (true) {
            System.out.println("\nКоманды: add, list, delete, save, exit");
            String command = scanner.nextLine().trim();

            try {
                switch (command) {
                    case "add" -> {
                        System.out.println("Введите контакт: ФИО;номер;email");
                        String input = scanner.nextLine();
                        String[] parts = input.split(";");
                        if (parts.length != 3) throw new IllegalArgumentException("Неверный формат ввода.");
                        contactService.add(new Contact(parts[0], parts[1], parts[2]));
                    }
                    case "list" -> contactService.getAll().forEach(System.out::println);
                    case "delete" -> {
                        System.out.println("Введите email для удаления:");
                        String email = scanner.nextLine();
                        contactService.delete(email);
                    }
                    case "save" -> {
                        contactService.saveToFile(saveFile);
                        System.out.println("Контакты сохранены в файл.");
                    }
                    case "exit" -> {
                        System.out.println("Выход из приложения.");
                        return;
                    }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
