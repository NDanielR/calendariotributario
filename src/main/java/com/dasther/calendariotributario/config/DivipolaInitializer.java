package com.dasther.calendariotributario.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.dasther.calendariotributario.client.DivipolaClient;
import com.dasther.calendariotributario.repository.MunicipalityRepository;
import com.dasther.calendariotributario.service.DivipolaService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class DivipolaInitializer implements CommandLineRunner {

    private final DivipolaClient divipolaClient;
    private final DivipolaService divipolaService;
    private final MunicipalityRepository municipalityRepository;

    @Override
    public void run(String... args) {

        if (municipalityRepository.count() == 0) {

            var locations = divipolaClient.getLocations();

            divipolaService.synchronize(locations);

            log.info("Catálogo DIVIPOLA sincronizado");
        }
    }
}
