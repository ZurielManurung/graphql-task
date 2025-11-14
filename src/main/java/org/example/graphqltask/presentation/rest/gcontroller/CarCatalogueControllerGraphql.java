package org.example.graphqltask.presentation.rest.gcontroller;

import org.example.graphqltask.domain.Car;
import org.example.graphqltask.domain.CarCatalogue;
import org.example.graphqltask.usecase.CarCatalogueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
public class CarCatalogueControllerGraphql {

    @Autowired
    private CarCatalogueService carCatalogueService;

    @QueryMapping
    public List<CarCatalogue> getCatalogues(){
        return carCatalogueService.getAllCatalogues();
    }

    @QueryMapping
    public CarCatalogue getCatalogueById(@Argument UUID id) {
        return carCatalogueService.getCarCatalogueById(id);
    }
}
