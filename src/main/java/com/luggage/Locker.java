package com.luggage;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "locker")
public class Locker {
    @Id
    @Column(name = "locker_id")
    private int lockerId;

    @ManyToOne
    @JoinColumn(name = "section_id", nullable = false)
    private Section section;

    @Column(name = "floor", nullable = false)
    private int floor;

    @Column(name = "location", nullable = false, length = 100)
    private String location;

    @OneToMany(mappedBy = "locker")
    private List<Storage> storages;

    // Getters and Setters
    public int getLockerId() {
        return lockerId;
    }

    public void setLockerId(int lockerId) {
        this.lockerId = lockerId;
    }

    public Section getSection() {
        return section;
    }

    public void setSection(Section section) {
        this.section = section;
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

    public List<Storage> getStorages() {
        return storages;
    }

    public void setStorages(List<Storage> storages) {
        this.storages = storages;
    }
}
