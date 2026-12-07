package com.luggage;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/*
  Колекція, в якій зберігається документ бази даних MongoDB, що представляє сутність рядка з таблиці розміщення багажу в комірках за квитанціями.
*/
@Document(collection = "luggage-storage")
public class LuggageStorage {
    @Id
    private String id;
    private String receiptNumber;
    private String dateReceived;
    private String passenger;
    private String lockerNumber;
    private String section;
    private String maxWeightKg;
    private String floor;
    private String location;
    private String storageHours;
    private String luggageItems;

    public LuggageStorage(String receiptNumber, String dateReceived, String passenger, String lockerNumber,
                          String section, String maxWeightKg, String floor, String location,
                          String storageHours, String luggageItems) {
        this.receiptNumber = receiptNumber;
        this.dateReceived = dateReceived;
        this.passenger = passenger;
        this.lockerNumber = lockerNumber;
        this.section = section;
        this.maxWeightKg = maxWeightKg;
        this.floor = floor;
        this.location = location;
        this.storageHours = storageHours;
        this.luggageItems = luggageItems;
    }

    @Override
    public String toString() {
        return "LuggageStorage {" +
                " id=\"" + id + "\"\n" +
                " receiptNumber=\"" + receiptNumber + "\"\n" +
                " dateReceived=\"" + dateReceived + "\"\n" +
                " passenger=\"" + passenger + "\"\n" +
                " lockerNumber=\"" + lockerNumber + "\"\n" +
                " section=\"" + section + "\"\n" +
                " maxWeightKg=\"" + maxWeightKg + "\"\n" +
                " floor=\"" + floor + "\"\n" +
                " location=\"" + location + "\"\n" +
                " storageHours=\"" + storageHours + "\"\n" +
                " luggageItems=\"" + luggageItems + "\"\n" +
                "}";
    }
}
