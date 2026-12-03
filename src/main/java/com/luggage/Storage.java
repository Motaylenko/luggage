package com.luggage;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "storage", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"receipt_id", "locker_id"})
})
public class Storage {
    @Id
    @Column(name = "storage_id")
    private int storageId;

    @ManyToOne
    @JoinColumn(name = "receipt_id", nullable = false)
    private Receipt receipt;

    @ManyToOne
    @JoinColumn(name = "locker_id", nullable = false)
    private Locker locker;

    @Column(name = "storage_hours", nullable = false)
    private int storageHours;

    @OneToMany(mappedBy = "storage")
    private List<Item> items;

    // Getters and Setters
    public int getStorageId() {
        return storageId;
    }

    public void setStorageId(int storageId) {
        this.storageId = storageId;
    }

    public Receipt getReceipt() {
        return receipt;
    }

    public void setReceipt(Receipt receipt) {
        this.receipt = receipt;
    }

    public Locker getLocker() {
        return locker;
    }

    public void setLocker(Locker locker) {
        this.locker = locker;
    }

    public int getStorageHours() {
        return storageHours;
    }

    public void setStorageHours(int storageHours) {
        this.storageHours = storageHours;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }
}
