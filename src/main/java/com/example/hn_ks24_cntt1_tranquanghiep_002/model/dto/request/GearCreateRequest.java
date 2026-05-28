package com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.request;

import com.example.hn_ks24_cntt1_tranquanghiep_002.model.constant.GearType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GearCreateRequest {
    @NotBlank(message = "Ten khong duoc de trong")
    private String ProductName;

    @NotBlank(message = "Ma code khong duoc de trong")
    private String SerialCode;

    @Min(value = 0,message = "Gia khong duoc nho hon 0")
    private Double Price;

    @NotNull(message = "Khong duoc de trong")
    private GearType Type;
}
