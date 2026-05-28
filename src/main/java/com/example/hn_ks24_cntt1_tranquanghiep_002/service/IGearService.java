package com.example.hn_ks24_cntt1_tranquanghiep_002.service;


import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.request.GearCreateRequest;
import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.request.GearUpdateRequest;
import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.response.GearResponse;
import org.springframework.data.domain.Page;

public interface IGearService {
    GearResponse create(GearCreateRequest request);
    Page<GearResponse> getAll(
            String keyword,
            int size,
            int page
    );
    GearResponse update(Long id, GearUpdateRequest request);
    void delete(Long id);
}
