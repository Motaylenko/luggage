package com.luggage;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Головний клас програми для роботи з базою даних камери схову.
 * 
 * <p>Цей клас використовує ORM фреймворк Hibernate для взаємодії з базою даних. Він виконує дві основні операції:
 * <ul>
 *   <li>Перша транзакція: Додавання даних до таблиць passenger, section, locker, receipt, storage та item.</li>
 *   <li>Друга транзакція: Виконання запиту для отримання інформації про розміщення багажу в комірках за квитанціями (1НФ).</li>
 * </ul>
 * </p>
 * 
 * <p>Клас використовує наступні Entity класи таблиць бази даних:
 * <ul>
 *   <li>{@link Passenger}</li>
 *   <li>{@link Section}</li>
 *   <li>{@link Locker}</li>
 *   <li>{@link Receipt}</li>
 *   <li>{@link Storage}</li>
 *   <li>{@link Item}</li>
 * </ul>
 * </p>
 * 
 * <p>Запит у другій транзакції повертає об'єкти {@link LuggageInfoDTO}, які містять інформацію про квитанцію, дату приймання, пасажира, комірку, секцію, граничну масу, поверх, розташування, години зберігання та предмет багажу.</p>
 * 
 * <p>Для запуску програми необхідно мати налаштований файл конфігурації Hibernate (hibernate.cfg.xml).</p>
 * 
 * @see Passenger
 * @see Section
 * @see Locker
 * @see Receipt
 * @see Storage
 * @see Item
 * @see LuggageInfoDTO
 */
public class MainApp {
    public static void main(String[] args) {
        // Створення фабрики сесій Hibernate
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Passenger.class)
                .addAnnotatedClass(Section.class)
                .addAnnotatedClass(Locker.class)
                .addAnnotatedClass(Receipt.class)
                .addAnnotatedClass(Storage.class)
                .addAnnotatedClass(Item.class)
                .buildSessionFactory();

        // Перша транзакція: Додавання даних
        try (Session session = factory.openSession()) {
            // Початок транзакції
            session.beginTransaction();

            // Додавання даних в passenger
            Passenger passenger1 = new Passenger();
            passenger1.setPassengerId(1);
            passenger1.setFullName("Лідія Коваль");

            Passenger passenger2 = new Passenger();
            passenger2.setPassengerId(2);
            passenger2.setFullName("Олег Білик");

            Passenger passenger3 = new Passenger();
            passenger3.setPassengerId(3);
            passenger3.setFullName("Іванна Ткач");

            session.save(passenger1);
            session.save(passenger2);
            session.save(passenger3);

            // Додавання даних в section
            Section section1 = new Section();
            section1.setSectionId(1);
            section1.setSectionName("Мала");
            section1.setMaxWeight(new BigDecimal("15.00"));

            Section section2 = new Section();
            section2.setSectionId(2);
            section2.setSectionName("Велика");
            section2.setMaxWeight(new BigDecimal("30.00"));

            session.save(section1);
            session.save(section2);

            // Додавання даних в locker
            Locker locker11 = new Locker();
            locker11.setLockerId(11);
            locker11.setSection(section1);
            locker11.setFloor(1);
            locker11.setLocation("Ліве крило");

            Locker locker12 = new Locker();
            locker12.setLockerId(12);
            locker12.setSection(section1);
            locker12.setFloor(1);
            locker12.setLocation("Ліве крило");

            Locker locker31 = new Locker();
            locker31.setLockerId(31);
            locker31.setSection(section2);
            locker31.setFloor(2);
            locker31.setLocation("Праве крило");

            Locker locker32 = new Locker();
            locker32.setLockerId(32);
            locker32.setSection(section2);
            locker32.setFloor(2);
            locker32.setLocation("Праве крило");

            session.save(locker11);
            session.save(locker12);
            session.save(locker31);
            session.save(locker32);

            // Додавання даних в receipt
            Receipt receipt1501 = new Receipt();
            receipt1501.setReceiptId(1501);
            receipt1501.setDateReceived(LocalDate.parse("2026-09-02"));
            receipt1501.setPassenger(passenger1);

            Receipt receipt1502 = new Receipt();
            receipt1502.setReceiptId(1502);
            receipt1502.setDateReceived(LocalDate.parse("2026-09-03"));
            receipt1502.setPassenger(passenger2);

            Receipt receipt1503 = new Receipt();
            receipt1503.setReceiptId(1503);
            receipt1503.setDateReceived(LocalDate.parse("2026-09-05"));
            receipt1503.setPassenger(passenger3);

            Receipt receipt1504 = new Receipt();
            receipt1504.setReceiptId(1504);
            receipt1504.setDateReceived(LocalDate.parse("2026-09-07"));
            receipt1504.setPassenger(passenger2);

            Receipt receipt1505 = new Receipt();
            receipt1505.setReceiptId(1505);
            receipt1505.setDateReceived(LocalDate.parse("2026-09-09"));
            receipt1505.setPassenger(passenger1);

            session.save(receipt1501);
            session.save(receipt1502);
            session.save(receipt1503);
            session.save(receipt1504);
            session.save(receipt1505);

            // Додавання даних в storage
            Storage storage1 = createStorage(1, receipt1501, locker11, 3);
            Storage storage2 = createStorage(2, receipt1501, locker12, 5);
            Storage storage3 = createStorage(3, receipt1501, locker32, 4);
            Storage storage4 = createStorage(4, receipt1502, locker12, 4);
            Storage storage5 = createStorage(5, receipt1502, locker31, 6);
            Storage storage6 = createStorage(6, receipt1503, locker11, 2);
            Storage storage7 = createStorage(7, receipt1503, locker32, 8);
            Storage storage8 = createStorage(8, receipt1503, locker12, 6);
            Storage storage9 = createStorage(9, receipt1504, locker31, 5);
            Storage storage10 = createStorage(10, receipt1504, locker32, 7);
            Storage storage11 = createStorage(11, receipt1505, locker11, 4);
            Storage storage12 = createStorage(12, receipt1505, locker31, 6);

            session.save(storage1);
            session.save(storage2);
            session.save(storage3);
            session.save(storage4);
            session.save(storage5);
            session.save(storage6);
            session.save(storage7);
            session.save(storage8);
            session.save(storage9);
            session.save(storage10);
            session.save(storage11);
            session.save(storage12);

            // Додавання даних в item
            session.save(createItem(1, storage1, "Валіза синя"));
            session.save(createItem(2, storage1, "Парасоля чорна"));
            session.save(createItem(3, storage2, "Рюкзак зелений"));
            session.save(createItem(4, storage3, "Рюкзак зелений"));
            session.save(createItem(5, storage4, "Сумка спортивна"));
            session.save(createItem(6, storage4, "Пакет білий"));
            session.save(createItem(7, storage5, "Валіза сіра"));
            session.save(createItem(8, storage6, "Рюкзак червоний"));
            session.save(createItem(9, storage6, "Парасоля жовта"));
            session.save(createItem(10, storage7, "Валіза велика"));
            session.save(createItem(11, storage8, "Сумка спортивна"));
            session.save(createItem(12, storage8, "Пакет білий"));
            session.save(createItem(13, storage9, "Сумка чорна"));
            session.save(createItem(14, storage9, "Пакет синій"));
            session.save(createItem(15, storage10, "Рюкзак малий"));
            session.save(createItem(16, storage11, "Валіза біла"));
            session.save(createItem(17, storage12, "Сумка дорожня"));
            session.save(createItem(18, storage12, "Парасоля зелена"));

            // Підтвердження транзакції
            session.getTransaction().commit();
            System.out.println("Дані успішно збережено!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Друга транзакція: Виконання запиту
        try (Session session = factory.openSession()) {
            // Початок транзакції
            session.beginTransaction();

            // Виконання запиту
            String hql = "SELECT new com.luggage.LuggageInfoDTO(" +
                    "r.receiptId, r.dateReceived, p.fullName, " +
                    "l.lockerId, sec.sectionName, sec.maxWeight, " +
                    "l.floor, l.location, s.storageHours, it.itemDescription) " +
                    "FROM Item it " +
                    "JOIN it.storage s " +
                    "JOIN s.receipt r " +
                    "JOIN r.passenger p " +
                    "JOIN s.locker l " +
                    "JOIN l.section sec " +
                    "ORDER BY r.receiptId, l.lockerId, it.itemId";

            List<LuggageInfoDTO> results = session.createQuery(hql, LuggageInfoDTO.class).getResultList();

            // Обробка результатів
            for (LuggageInfoDTO info : results) {
                System.out.println("Номер квитанції: " + info.getReceiptId());
                System.out.println("Дата приймання: " + info.getDateReceived());
                System.out.println("Пасажир: " + info.getPassengerName());
                System.out.println("Номер комірки: " + info.getLockerId());
                System.out.println("Секція: " + info.getSectionName());
                System.out.println("Гранична маса, кг: " + info.getMaxWeight());
                System.out.println("Поверх: " + info.getFloor());
                System.out.println("Розташування: " + info.getLocation());
                System.out.println("Годин зберігання: " + info.getStorageHours());
                System.out.println("Предмет багажу: " + info.getItemDescription());
                System.out.println("--------------------------------------------------");
            }

            // Підтвердження транзакції
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.flush();
            factory.close();
        }
    }

    private static Storage createStorage(int storageId, Receipt receipt, Locker locker, int storageHours) {
        Storage storage = new Storage();
        storage.setStorageId(storageId);
        storage.setReceipt(receipt);
        storage.setLocker(locker);
        storage.setStorageHours(storageHours);
        return storage;
    }

    private static Item createItem(int itemId, Storage storage, String itemDescription) {
        Item item = new Item();
        item.setItemId(itemId);
        item.setStorage(storage);
        item.setItemDescription(itemDescription);
        return item;
    }
}
