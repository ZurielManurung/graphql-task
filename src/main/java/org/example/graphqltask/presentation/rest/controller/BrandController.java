package org.example.graphqltask.presentation.rest.controller;

import org.example.graphqltask.presentation.dto.req.CreateBrandReqDto;
import org.example.graphqltask.presentation.dto.res.CreateBrandResDto;
import org.example.graphqltask.usecase.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/brand")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @PostMapping("/create")
    public ResponseEntity<CreateBrandResDto> createBrand(@RequestBody CreateBrandReqDto request){

        CreateBrandResDto response = brandService.createBrand(request);
        return ResponseEntity.ok(response);
    }
}
