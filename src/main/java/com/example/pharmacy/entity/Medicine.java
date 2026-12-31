package com.example.pharmacy.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "medicines")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medicine implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "medicine_name", nullable = false)
    private String medicineName;

    private String description;

    private Double price;

    private Integer quantity;

    @Column(name = "status_stock")
    private String statusStock;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;
}
