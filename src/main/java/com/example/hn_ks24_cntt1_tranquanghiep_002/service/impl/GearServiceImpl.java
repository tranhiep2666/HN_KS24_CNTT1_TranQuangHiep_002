package com.example.hn_ks24_cntt1_tranquanghiep_002.service.impl;

import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.request.GearCreateRequest;
import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.request.GearUpdateRequest;
import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.response.GearResponse;
import com.example.hn_ks24_cntt1_tranquanghiep_002.model.entity.GamingGear;
import com.example.hn_ks24_cntt1_tranquanghiep_002.repository.GearRepository;
import com.example.hn_ks24_cntt1_tranquanghiep_002.service.IGearService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GearServiceImpl implements IGearService {

    private final GearRepository repository;

    @Override
    public GearResponse create(GearCreateRequest request) {
        GamingGear gear = GamingGear.builder()
                .ProductName(request.getProductName())
                .SerialCode(request.getSerialCode())
                .Price(request.getPrice())
                .Type(request.getType())
                .IsDeleted(false)
                .build();
        repository.save(gear);
        return GearResponse.builder()
                .Id(gear.getId())
                .ProductName(gear.getProductName())
                .SerialCode(gear.getSerialCode())
                .Price(gear.getPrice())
                .Type(gear.getType())
                .build();
    }

    @Override
    public Page<GearResponse> getAll(String keyword, int size, int page) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").descending()
        );
        Page<GamingGear> gears;
        if(keyword == null || keyword .isBlank()){
            gears = repository.findByIs_DeletedFalse(pageable);
        }else{
            gears = repository.findByProductNameContainingIgnoreCaseAndIs_DeletedFalse(keyword,pageable);
        }
        return gears.map(gear -> GearResponse.builder()
                .Id(gear.getId())
                .ProductName(gear.getProductName())
                .SerialCode(gear.getSerialCode())
                .Price(gear.getPrice())
                .Type(gear.getType())
                .build());

    }

    @Override
    public GearResponse update(Long id, GearUpdateRequest request) {
        GamingGear gear = repository.findByIdAndIs_DeletedFalse(id).orElse(null);
        if(gear == null){
            return null;
        }
        gear.setProductName(request.getProductName());
        gear.setSerialCode(request.getSerialCode());
        gear.setPrice(request.getPrice());
        gear.setType(request.getType());
        repository.save(gear);
        return  GearResponse.builder()
                .Id(gear.getId())
                .ProductName(gear.getProductName())
                .SerialCode(gear.getSerialCode())
                .Price(gear.getPrice())
                .Type(gear.getType())
                .build();
    }

    @Override
    public void delete(Long id) {
        GamingGear gear = repository.findByIdAndIs_DeletedFalse(id).orElse(null);
        if(gear!=null){
            gear.setIsDeleted(true);
            repository.save(gear);
        }
    }
}
