package org.example.graphqltask.presentation.rest.gcontroller;

import org.example.graphqltask.domain.Car;
import org.example.graphqltask.usecase.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
public class CarControllerGraphql {

    @Autowired
    private CarService carService;

    @QueryMapping
    public List<Car> getCars() {
        return carService.getAllCars();
    }

    @QueryMapping
    public Car getCarById(@Argument UUID id) {
        return carService.getCarById(id);
    }
}
