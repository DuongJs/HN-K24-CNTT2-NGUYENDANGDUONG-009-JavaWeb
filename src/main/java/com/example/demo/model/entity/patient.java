package com.example.demo.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "patient")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "disease")
    private String disease;

    @Column(name = "treatment_fee")
    private Double treatmentFee;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private status status;

    @Column(name = "is_deleted")
    private Boolean isDeleted;


}
