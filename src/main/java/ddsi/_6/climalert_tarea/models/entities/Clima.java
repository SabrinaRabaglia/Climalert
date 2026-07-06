package ddsi._6.climalert_tarea.models.entities;

import lombok.Data;

@Data
public class Clima {
    private Long id;
    private String fecha;
    //@JsonProperty("location")
    private Ubicacion ubicacion;
    private double humedad;
    private double temperatura;

    public Clima(Ubicacion ubicacion, double humedad, double temperatura, String fecha) {
        this.fecha = fecha;
        this.ubicacion = ubicacion;
        this.humedad = humedad;
        this.temperatura = temperatura;
    }
}
