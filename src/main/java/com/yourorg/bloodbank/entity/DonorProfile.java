package com.yourorg.bloodbank.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "donor_profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DonorProfile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "name")
    private String name;
    private Long id;
    private Long userId;
    private String bloodType;
    private String city;
    private String phone;
    private boolean available;
}
