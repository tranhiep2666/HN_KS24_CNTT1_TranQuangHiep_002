package com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.response;

import com.example.hn_ks24_cntt1_tranquanghiep_002.model.constant.GearType;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GearResponse {
    private Long Id;
    private String ProductName;
    private String SerialCode;
    private Double Price;
    private GearType Type;
}
