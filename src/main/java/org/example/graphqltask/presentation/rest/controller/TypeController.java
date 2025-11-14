package org.example.graphqltask.presentation.rest.controller;

import org.example.graphqltask.presentation.dto.req.CreateTypeReqDto;
import org.example.graphqltask.presentation.dto.res.CreateTypeResDto;
import org.example.graphqltask.usecase.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/type")
public class TypeController {

    @Autowired
    private TypeService typeService;

    @PostMapping("/create")
    private ResponseEntity<CreateTypeResDto> createType(@RequestBody CreateTypeReqDto request){
        CreateTypeResDto response = typeService.createType(request);
        return ResponseEntity.ok(response);
    }
}
