package org.example.graphqltask.presentation.rest.controller;

import org.example.graphqltask.presentation.dto.req.CreateBrandReqDto;
import org.example.graphqltask.presentation.dto.req.CreateCarReqDto;
import org.example.graphqltask.presentation.dto.res.CreateCarResDto;
import org.example.graphqltask.usecase.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/car")
public class CarController {

    @Autowired
    private CarService carService;

    @PostMapping("/create")
    private ResponseEntity<CreateCarResDto> createCar(@RequestBody CreateCarReqDto request){
        CreateCarResDto response = carService.createCar(request);
        return ResponseEntity.ok(response);
    }
}
