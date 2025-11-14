package org.example.graphqltask.usecase;

import org.example.graphqltask.domain.Brand;
import org.example.graphqltask.domain.Car;
import org.example.graphqltask.domain.Type;
import org.example.graphqltask.presentation.dto.req.CreateCarReqDto;
import org.example.graphqltask.presentation.dto.res.CreateCarResDto;
import org.example.graphqltask.repository.pgsql.BrandRepository;
import org.example.graphqltask.repository.pgsql.CarRepository;
import org.example.graphqltask.repository.pgsql.TypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CarService {

    @Autowired
    private BrandRepository brandRepository;

    @Autowired
    private TypeRepository typeRepository;

    @Autowired
    private CarRepository carRepository;

    public CreateCarResDto createCar(CreateCarReqDto request) {
        // Ambil Brand
        Brand brand = brandRepository.findById(request.getBrandId())
                .orElseThrow(() -> new IllegalArgumentException("Brand not found"));

        // Ambil Type
        Type type = typeRepository.findById(request.getTypeId())
                .orElseThrow(() -> new IllegalArgumentException("Type not found"));

        // Buat dan simpan Car
        Car car = Car.builder()
                .carId(UUID.randomUUID())
                .name(request.getName())
                .brand(brand)
                .type(type)
                .color(request.getColor())
                .transmission(request.getTransmission())
                .isElectric(request.getIsElectric())
                .build();

        carRepository.save(car);
        return new CreateCarResDto("Car created successfully") ;
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(UUID id) {
        return carRepository.findById(id).orElse(null);
    }

}
