package com.dasther.calendariotributario.client;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import com.dasther.calendariotributario.exception.divipola.DivipolaConnectionException;
import com.dasther.calendariotributario.exception.divipola.DivipolaEmptyDataException;
import com.dasther.calendariotributario.exception.divipola.DivipolaInvalidDataException;
import com.dasther.calendariotributario.model.dto.divipola.DivipolaDto;

@Component
public class DivipolaClient {

    private static final Integer PAGE_SIZE = 1000;

    private final RestClient restClient;

    public DivipolaClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://www.datos.gov.co")
                .build();
    }

    public List<DivipolaDto> getLocations() {

        List<DivipolaDto> locations = new ArrayList<>();

        Integer offset = 0;

        try {
            while (true) {

                final Integer currentOffset = offset;

                DivipolaDto[] response = restClient.get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/resource/gdxc-w37w.json")
                                .queryParam("$limit", PAGE_SIZE)
                                .queryParam("$offset", currentOffset)
                                .queryParam("$order", "cod_mpio")
                                .build())
                        .retrieve()
                        .body(DivipolaDto[].class);

                if (response == null) {
                    throw new DivipolaInvalidDataException(
                        "La API DIVIPOLA devolvio una respuesta nula");
                }

                if (response.length == 0) {
                    break;                    
                }

                locations.addAll(Arrays.asList(response));

                if (response.length < PAGE_SIZE) {
                    break;
                }

                offset += PAGE_SIZE;
            }
        }catch (ResourceAccessException | RestClientResponseException ex) {
            throw new DivipolaConnectionException(ex);
        }catch (RestClientException ex){
            throw new DivipolaInvalidDataException(ex);
        }

        if (locations.isEmpty()) {
            throw new DivipolaEmptyDataException();
        }

        return locations;
    }
}
