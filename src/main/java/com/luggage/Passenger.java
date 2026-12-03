package com.luggage;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "passenger")
public class Passenger {
    @Id
    @Column(name = "passenger_id")
    private int passengerId;

    @Column(name = "full_name", nullable = false, length = 100, unique = true)
    private String fullName;

    @OneToMany(mappedBy = "passenger")
    private List<Receipt> receipts;

    // Getters and Setters
    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public List<Receipt> getReceipts() {
        return receipts;
    }

    public void setReceipts(List<Receipt> receipts) {
        this.receipts = receipts;
    }
}
