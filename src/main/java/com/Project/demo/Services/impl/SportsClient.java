package com.Project.demo.Services.impl;

import com.Project.demo.dto.SportsApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@Component
public class SportsClient {

    private final RestTemplate restTemplate;

    public SportsClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean isValidSport(Long sportId) {

        String url = "https://stapubox.com/sportslist/";

        ResponseEntity<SportsApiResponse[]> response =
                restTemplate.getForEntity(url, SportsApiResponse[].class);

        return Arrays.stream(response.getBody())
                .anyMatch(s -> s.getId().equals(sportId));
    }
}

