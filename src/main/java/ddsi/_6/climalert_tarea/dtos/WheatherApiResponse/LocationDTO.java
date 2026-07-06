package ddsi._6.climalert_tarea.dtos.WheatherApiResponse;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LocationDTO(
        @JsonProperty("name")
        String nombre,

        @JsonProperty("lat")
        double latitud,

        @JsonProperty("lon")
        double longitud
) {
}
