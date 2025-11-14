package org.example.graphqltask.usecase;

import org.example.graphqltask.domain.Brand;
import org.example.graphqltask.presentation.dto.req.CreateBrandReqDto;
import org.example.graphqltask.presentation.dto.req.CreateTypeReqDto;
import org.example.graphqltask.presentation.dto.res.CreateBrandResDto;
import org.example.graphqltask.repository.pgsql.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class BrandService {

    @Autowired
    private BrandRepository brandRepository;

    public CreateBrandResDto createBrand (CreateBrandReqDto request) {
        Optional<Brand> existingBrand = brandRepository.findByName(request.getName());
        if (existingBrand.isPresent()) {
            throw new IllegalArgumentException("Brand Already Exists!");
        }
        Date date = Date.from(
                request.getEstablishedAt()
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
        );

        Brand brand = Brand.builder()
                .brandId(UUID.randomUUID())
                .name(request.getName())
                .country(request.getCountry())
                .establishedAt(date)
                .build();

        brandRepository.save(brand);
        return new CreateBrandResDto("Brand created successfully");
    }
}
