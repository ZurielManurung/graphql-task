package org.example.graphqltask.presentation.dto.res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCarResDto {

    @JsonProperty("message")
    private String message;

    public CreateCarResDto(String message) {
        this.message = message;
    }
}
