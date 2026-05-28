package com.example.hn_ks24_cntt1_tranquanghiep_002.controller;

import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.request.GearCreateRequest;
import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.request.GearUpdateRequest;
import com.example.hn_ks24_cntt1_tranquanghiep_002.model.dto.response.GearResponse;
import com.example.hn_ks24_cntt1_tranquanghiep_002.service.IGearService;
import com.example.hn_ks24_cntt1_tranquanghiep_002.service.impl.GearServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/gears")
@RequiredArgsConstructor
public class GearController {
    private final GearServiceImpl service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GearResponse create(@Valid @RequestBody GearCreateRequest request){
        return service.create(request);
    }

    @GetMapping
    public Page<GearResponse> getAll(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        return service.getAll(keyword,page,size);
    }

    @PutMapping("/{id}")
    public GearResponse update(@PathVariable Long id,
                               @Valid @RequestBody GearUpdateRequest request){
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "Xoa thanh cong";
    }

}
