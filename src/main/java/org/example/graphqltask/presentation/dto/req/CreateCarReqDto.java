package org.example.graphqltask.presentation.dto.req;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateCarReqDto {
    @JsonProperty("name")
    private String name;

    @JsonProperty("type_id")
    private UUID typeId;

    @JsonProperty("brand_id")
    private UUID brandId;

    @JsonProperty("color")
    private String color;

    @JsonProperty("transmission")
    private String transmission;

    @JsonProperty("is_electric")
    private Boolean isElectric;
}