package org.example.graphqltask.usecase;

import org.example.graphqltask.domain.Brand;
import org.example.graphqltask.domain.Type;
import org.example.graphqltask.presentation.dto.req.CreateBrandReqDto;
import org.example.graphqltask.presentation.dto.req.CreateTypeReqDto;
import org.example.graphqltask.presentation.dto.res.CreateBrandResDto;
import org.example.graphqltask.presentation.dto.res.CreateTypeResDto;
import org.example.graphqltask.repository.pgsql.TypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class TypeService {

    @Autowired
    private TypeRepository typeRepository;

    public CreateTypeResDto createType (CreateTypeReqDto request) {
        Optional<Type> existingType = typeRepository.findByName(request.getName());
        if (existingType.isPresent()) {
            throw new IllegalArgumentException("Type Already Exists!");
        }

        Type type = Type.builder()
                .typeId(UUID.randomUUID())
                .name(request.getName())
                .build();

        typeRepository.save(type);

        return new CreateTypeResDto("Type created successfully");
    }
}
