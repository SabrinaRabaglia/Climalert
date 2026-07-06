package ddsi._6.climalert_tarea.services;

import ddsi._6.climalert_tarea.dtos.WheatherApiResponse.WeatherResponseDTO;

public interface WeatherApiService {
    WeatherResponseDTO getCurrentWeather();
}
