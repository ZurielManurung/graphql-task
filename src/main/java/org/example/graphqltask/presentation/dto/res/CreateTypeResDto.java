package org.example.graphqltask.presentation.dto.res;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTypeResDto {
    @JsonProperty("message")
    private String message;

    public CreateTypeResDto(String message) {
        this.message = message;
    }
}
