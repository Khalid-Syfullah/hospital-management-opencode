package com.hospital.ward.entity;

import com.hospital.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "wards", indexes = {
        @Index(name = "idx_ward_name", columnList = "name"),
        @Index(name = "idx_ward_type", columnList = "type")
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Ward extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String type;

    private String location;

    private int totalBeds;

    @Column(columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "ward", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Bed> beds = new ArrayList<>();
}