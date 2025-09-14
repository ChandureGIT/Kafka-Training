// File: Kafka-consumer-wikimedia/src/main/java/com/springboot/entity/NumberStore.java
package com.springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "number_store")
public class NumberStore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long number;

    // Constructors
    public NumberStore() {}

    public NumberStore(Long number) {
        this.number = number;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }
}