package com.example.hn_ks24_cntt1_tranquanghiep_002.model.entity;

import com.example.hn_ks24_cntt1_tranquanghiep_002.model.constant.GearType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "gaminggears")
@Builder
public class GamingGear {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String ProductName;

    private String SerialCode;

    private Double Price;

    private GearType Type;

    private Boolean IsDeleted = false;
}
