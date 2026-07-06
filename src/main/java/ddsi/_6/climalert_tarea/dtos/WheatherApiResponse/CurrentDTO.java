package ddsi._6.climalert_tarea.dtos.WheatherApiResponse;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CurrentDTO(
        @JsonProperty("last_updated")
        String fecha,

       @JsonProperty("humidity")
        double humedad,

       @JsonProperty("temp_c")
        double temperatura
) {
}
