package com.hospital.pharmacy.entity;

import com.hospital.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medications", indexes = {
        @Index(name = "idx_medication_name", columnList = "name"),
        @Index(name = "idx_category", columnList = "category")
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Medication extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    private String genericName;

    private String brandName;

    @Column(nullable = false)
    private String category;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String manufacturer;

    private String unit;

    private int currentStock;

    private int minimumStock;

    private double unitPrice;

    private LocalDate expiryDate;

    private boolean requiresPrescription = false;

    @OneToMany(mappedBy = "medication", cascade = CascadeType.ALL)
    @Builder.Default
    private List<DispensingRecord> dispensingRecords = new ArrayList<>();
}