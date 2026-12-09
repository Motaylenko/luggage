package com.luggage;

import com.opencsv.CSVReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Додаток для керування базою даних камери схову багажу у MongoDB / MongoDB Atlas.
 *
 * @SpringBootApplication - анотація для позначення головного класу Spring Boot додатку.
 *
 * Клас реалізує CommandLineRunner для виконання коду після запуску додатку.
 *
 * Методи:
 * - main(String[] args): запускає додаток Spring Boot.
 * - run(String... args): метод, що виконується після запуску додатку. Виводить меню для користувача.
 * - addLuggageFromCsv(): додає записи про розміщення багажу з CSV-файлу до бази даних.
 * - viewAllLuggage(): виводить усі записи про розміщення багажу з бази даних.
 * - dropAllLuggage(): видаляє всі записи про розміщення багажу з бази даних.
 *
 * Поля:
 * - luggageStorageRepository: репозиторій для роботи з документами розміщення багажу.
 *
 * Використовує:
 * - Scanner для зчитування вводу користувача.
 * - CSVReader для зчитування даних з CSV-файлу.
 * - LuggageStorage для представлення документа розміщення багажу.
 * - LuggageStorageRepository для взаємодії з базою даних MongoDB.
 */
@SpringBootApplication
public class LuggageApplication implements CommandLineRunner {

    @Autowired
    private LuggageStorageRepository luggageStorageRepository;

    public static void main(String[] args) {
        SpringApplication.run(LuggageApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Додати дані розміщення багажу з CSV-файлу");
            System.out.println("2. Подивитись розміщення багажу");
            System.out.println("3. Видалити дані розміщення багажу");
            System.out.println("4. Вихід");
            System.out.print("Введіть номер команди (1-4): ");
            if (!scanner.hasNextInt()) {
                String invalidInput = scanner.nextLine();
                System.out.println("Некоректне введення \"" + invalidInput + "\". Введіть число від 1 до 4.");
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addLuggageFromCsv();
                    break;
                case 2:
                    viewAllLuggage();
                    break;
                case 3:
                    dropAllLuggage();
                    break;
                case 4:
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Номер команди некоректний. Спробуй ще.");
            }
        }
    }

    private void addLuggageFromCsv() {
        try (CSVReader reader = new CSVReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream("luggage.csv"),
                StandardCharsets.UTF_8))) {
            List<String[]> records = reader.readAll();

            records.remove(0); // Видалити перший рядок з назвами стовпців

            List<LuggageStorage> luggageList = new ArrayList<>();
            for (String[] record : records) {
                LuggageStorage storage = new LuggageStorage(
                        record[0], // receiptNumber
                        record[1], // dateReceived
                        record[2], // passenger
                        record[3], // lockerNumber
                        record[4], // section
                        record[5], // maxWeightKg
                        record[6], // floor
                        record[7], // location
                        record[8], // storageHours
                        record[9]  // luggageItems
                );

                luggageList.add(storage);
            }

            // Очистити існуючі записи, щоб уникнути дублювання при повторному імпорті
            luggageStorageRepository.deleteAll();
            luggageStorageRepository.saveAll(luggageList);
            System.out.println(luggageList.size() + " документів з рядками розміщення багажу завантажено з CSV.");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Не вдалось завантажити записи розміщення багажу з CSV.");
        }
    }

    private void viewAllLuggage() {
        List<LuggageStorage> records = luggageStorageRepository.findAll();
        if (records.isEmpty()) {
            System.out.println("Документи з розміщенням багажу не знайдено.");
        } else {
            System.out.println("Знайдено " + records.size() + " документів розміщення багажу:");
            records.forEach(System.out::println);
        }
    }

    private void dropAllLuggage() {
        luggageStorageRepository.deleteAll();
        System.out.println("Дані розміщення багажу видалено.");
    }
}
