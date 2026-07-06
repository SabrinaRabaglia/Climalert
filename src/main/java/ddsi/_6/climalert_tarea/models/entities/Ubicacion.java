package ddsi._6.climalert_tarea.models.entities;
import lombok.Data;

@Data

public class Ubicacion {
    private Long id;
    private double latitud;
    private double longitud;
    private String nombre;

    public Ubicacion(double latitud, double longitud, String nombre) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.nombre = nombre;
    }
}
