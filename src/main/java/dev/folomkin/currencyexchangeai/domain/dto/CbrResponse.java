package dev.folomkin.currencyexchangeai.domain.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;

import java.util.Map;

public record CbrResponse(
        @JsonProperty("Date")
        String date,

        @JsonProperty("PreviousDate")
        String previousDate,

        @JsonProperty("PreviousURL")
        String previousUrl,

        @JsonProperty("Timestamp")
        String timestamp,

        @JsonProperty("Valute")
        Map<String, CurrencyEntity> valute
) { }
