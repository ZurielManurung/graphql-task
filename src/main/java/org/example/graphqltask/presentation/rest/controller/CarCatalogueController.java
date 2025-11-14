package org.example.graphqltask.presentation.rest.controller;

import org.example.graphqltask.presentation.dto.req.CreateCarCatalogueReqDto;
import org.example.graphqltask.presentation.dto.res.CreateCarCatalogueResDto;
import org.example.graphqltask.usecase.CarCatalogueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/car-catalogue")
public class CarCatalogueController {

    @Autowired
    private CarCatalogueService carCatalogueService;

    @PostMapping("/create")
    private ResponseEntity<CreateCarCatalogueResDto> createCarCatalogue(@RequestBody CreateCarCatalogueReqDto request){
        CreateCarCatalogueResDto response = carCatalogueService.createCarCatalogue(request);
        return ResponseEntity.ok(response);
    }
}
