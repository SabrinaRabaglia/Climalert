package ddsi._6.climalert_tarea.services.Impl;

import ddsi._6.climalert_tarea.dtos.WheatherApiResponse.WeatherResponseDTO;
import ddsi._6.climalert_tarea.services.WeatherApiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class WeatherApiServiceImpl implements WeatherApiService {
    private final WebClient webClient;
    private final String apiKey;
    private final String city;


    public WeatherApiServiceImpl(
            WebClient webClient,
            @Value("${weather.api.key}") String apiKey,
            @Value("${weather.api.city}") String city
    ) {
        this.webClient = webClient;
        this.apiKey = apiKey;
        this.city = city;
    }
    @Override
    public WeatherResponseDTO getCurrentWeather() {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/current.json")
                        .queryParam("key", apiKey)
                        .queryParam("q", city)
                        .build()
                )
                .retrieve()
                .bodyToMono(WeatherResponseDTO.class)
                .block();
    }
}
