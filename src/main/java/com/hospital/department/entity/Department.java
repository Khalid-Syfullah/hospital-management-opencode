package com.hospital.department.entity;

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
@Table(name = "departments", indexes = {
        @Index(name = "idx_department_name", columnList = "name", unique = true)
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Department extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String location;

    private String phoneNumber;

    private String email;

    @ManyToOne
    @JoinColumn(name = "head_of_department_id")
    private com.hospital.doctor.entity.Doctor headOfDepartment;

    @OneToMany(mappedBy = "department")
    @Builder.Default
    private List<com.hospital.doctor.entity.Doctor> doctors = new ArrayList<>();
}