package org.example.graphqltask.presentation.dto.res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCarCatalogueResDto {

    @JsonProperty("message")
    private String message;

    public CreateCarCatalogueResDto(String message) {
        this.message = message;
    }
}
