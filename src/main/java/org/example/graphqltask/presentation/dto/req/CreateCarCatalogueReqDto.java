package org.example.graphqltask.presentation.dto.req;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateCarCatalogueReqDto {
    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("price")
    private Integer price;

    @JsonProperty("stock")
    private Integer stock;

    @JsonProperty("car_id")
    private UUID carId;
}
