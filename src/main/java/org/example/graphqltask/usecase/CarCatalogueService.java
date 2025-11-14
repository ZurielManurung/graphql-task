package org.example.graphqltask.usecase;

import org.example.graphqltask.domain.Brand;
import org.example.graphqltask.domain.Car;
import org.example.graphqltask.domain.CarCatalogue;
import org.example.graphqltask.presentation.dto.req.CreateCarCatalogueReqDto;
import org.example.graphqltask.presentation.dto.res.CreateCarCatalogueResDto;
import org.example.graphqltask.repository.pgsql.CarCatalogueRepository;
import org.example.graphqltask.repository.pgsql.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CarCatalogueService {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private CarCatalogueRepository carCatalogueRepository;

    public CreateCarCatalogueResDto createCarCatalogue(CreateCarCatalogueReqDto request){

        Car car = carRepository.findById(request.getCarId())
                .orElseThrow(() -> new IllegalArgumentException("Car not found"));

        CarCatalogue carCatalogue = CarCatalogue.builder()
                .carCatalogueId(UUID.randomUUID())
                .stock(request.getStock())
                .price(request.getPrice())
                .ready(request.getReady())
                .car(car)
                .build();

        carCatalogueRepository.save(carCatalogue);
        return new CreateCarCatalogueResDto("Car Catalogue created successfully");
    }

    public List<CarCatalogue> getAllCatalogues() {
        return carCatalogueRepository.findAll();
    }

    public CarCatalogue getCarCatalogueById(UUID id) {
        return carCatalogueRepository.findById(id).orElse(null);
    }
}
