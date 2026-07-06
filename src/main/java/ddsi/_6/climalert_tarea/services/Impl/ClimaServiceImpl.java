package ddsi._6.climalert_tarea.services.Impl;

import ddsi._6.climalert_tarea.dtos.WheatherApiResponse.LocationDTO;
import ddsi._6.climalert_tarea.dtos.WheatherApiResponse.WeatherResponseDTO;
import ddsi._6.climalert_tarea.models.entities.Clima;
import ddsi._6.climalert_tarea.models.entities.Ubicacion;
import ddsi._6.climalert_tarea.repositories.ClimaRepository;
import ddsi._6.climalert_tarea.services.ClimaService;
import ddsi._6.climalert_tarea.services.WeatherApiService;
import org.springframework.stereotype.Service;

@Service
public class ClimaServiceImpl implements ClimaService {
    private final WeatherApiService weatherApiService;
    private final ClimaRepository climaRepository;

    public ClimaServiceImpl(WeatherApiService weatherApiService, ClimaRepository climaRepository) {
        this.weatherApiService = weatherApiService;
        this.climaRepository = climaRepository;
    }

    @Override
    public Clima obtenerYGuardarClima() {
        WeatherResponseDTO response = weatherApiService.getCurrentWeather();

        Clima clima = toClima(response);

        return climaRepository.save(clima);
    }

    @Override
    public Clima obtenerUltimoClima() {
        System.out.println("Tengo el último clima! ");

        return this.climaRepository.findUltimo();
    }

    private Clima toClima(WeatherResponseDTO response){
        return new Clima(toUbicacion(response.location()), response.current().humedad(),
                response.current().temperatura(),response.current().fecha());

    }
    private Ubicacion toUbicacion (LocationDTO location){
        return new Ubicacion(location.latitud(),location.longitud(), location.nombre());
    }
}
