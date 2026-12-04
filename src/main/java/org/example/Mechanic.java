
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

    protected Mechanic() {
    }

    public Mechanic(String name, String phone) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Mechanic name cannot be blank");
        }

        this.name = name;
        this.phone = phone;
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
}
