package org.example;

import jakarta.persistence.*;

@Entity
@Table(name = "mechanics")
public class Mechanic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String phone;

    private String specialization;

    protected Mechanic() {
    }

    public Mechanic(String name, String phone, String specialization) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Mechanic name cannot be blank");
        }

        this.name = name;
        this.phone = phone;
        this.specialization = specialization;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getSpecialization() {
        return specialization;
    }
}