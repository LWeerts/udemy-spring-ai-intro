package guru.springframework.springaiintro.model;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record GetCapitalWithInfoResponse(
        @JsonPropertyDescription("This is the city name") String capital,
        @JsonPropertyDescription("This is the population of the capital") String population,
        @JsonPropertyDescription("This is where the capital is located") String region,
        @JsonPropertyDescription("This is the primary language spoken in the capital") String language,
        @JsonPropertyDescription("This is the local currency") String currency
) {}
