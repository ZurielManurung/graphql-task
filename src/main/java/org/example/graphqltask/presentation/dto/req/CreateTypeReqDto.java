package org.example.graphqltask.presentation.dto.req;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTypeReqDto {
    @JsonProperty("name")
    private String name;
}
