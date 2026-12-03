package com.luggage;

import javax.persistence.*;

@Entity
@Table(name = "item", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"storage_id", "item_description"})
})
public class Item {
    @Id
    @Column(name = "item_id")
    private int itemId;

    @ManyToOne
    @JoinColumn(name = "storage_id", nullable = false)
    private Storage storage;

    @Column(name = "item_description", nullable = false, length = 150)
    private String itemDescription;

    // Getters and Setters
    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public Storage getStorage() {
        return storage;
    }

    public void setStorage(Storage storage) {
        this.storage = storage;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }
}
