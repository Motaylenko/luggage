package com.luggage;

import java.math.BigDecimal;
import java.time.LocalDate;

public class LuggageInfoDTO {
    private int receiptId;
    private LocalDate dateReceived;
    private String passengerName;
    private int lockerId;
    private String sectionName;
    private BigDecimal maxWeight;
    private int floor;
    private String location;
    private int storageHours;
    private String itemDescription;

    // Constructor
    public LuggageInfoDTO(int receiptId, LocalDate dateReceived, String passengerName, int lockerId, String sectionName, BigDecimal maxWeight, int floor, String location, int storageHours, String itemDescription) {
        this.receiptId = receiptId;
        this.dateReceived = dateReceived;
        this.passengerName = passengerName;
        this.lockerId = lockerId;
        this.sectionName = sectionName;
        this.maxWeight = maxWeight;
        this.floor = floor;
        this.location = location;
        this.storageHours = storageHours;
        this.itemDescription = itemDescription;
    }

    // Getters and Setters
    public int getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(int receiptId) {
        this.receiptId = receiptId;
    }

    public LocalDate getDateReceived() {
        return dateReceived;
    }

    public void setDateReceived(LocalDate dateReceived) {
        this.dateReceived = dateReceived;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public int getLockerId() {
        return lockerId;
    }

    public void setLockerId(int lockerId) {
        this.lockerId = lockerId;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public BigDecimal getMaxWeight() {
        return maxWeight;
    }

    public void setMaxWeight(BigDecimal maxWeight) {
        this.maxWeight = maxWeight;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getStorageHours() {
        return storageHours;
    }

    public void setStorageHours(int storageHours) {
        this.storageHours = storageHours;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }
}
