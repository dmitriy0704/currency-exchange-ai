package dev.folomkin.currencyexchangeai.integreation;

import dev.folomkin.currencyexchangeai.domain.dto.CbrResponse;
import dev.folomkin.currencyexchangeai.domain.entity.CharCode;
import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;
import dev.folomkin.currencyexchangeai.repository.CurrencyRepository;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class Integration {

    private final RestClient restClient;

    private final CurrencyRepository currencyRepository;

    private final ObjectMapper objectMapper;

    public Integration(RestClient restClient, CurrencyRepository currencyRepository, ObjectMapper objectMapper) {
        this.restClient = restClient;
        this.currencyRepository = currencyRepository;
        this.objectMapper = objectMapper;
    }

    private static final String EXTERNAL_URL =
            "https://www.cbr-xml-daily.ru/daily_json.js";

    public List<CurrencyEntity> externalRequest() {

        String rawJson = restClient
                .get()
                .uri(EXTERNAL_URL)
                .retrieve()
                .body(String.class);

        if (rawJson == null || rawJson.isEmpty()) {
            return List.of();
        }

        try {
            // 2. Распарсиваем текст в record вручную
            CbrResponse response = objectMapper.readValue(rawJson, CbrResponse.class);

            List<CurrencyEntity> valuteList = new ArrayList<>();
            if (response != null && response.valute() != null) {
                //-> Из ответа получаем список валют

                Map<String, CurrencyEntity> rates = response.valute();
                //-> Получаем только те валюты, CharCode которых указан в enum

                for (CharCode c : CharCode.values()) {
                    CurrencyEntity curr = rates.get(c.toString());
                    if (curr != null) {
                        LocalDateTime ldt = LocalDateTime
                                .parse(response.timestamp(),
                                        DateTimeFormatter.ISO_OFFSET_DATE_TIME);

                        curr.setResponseTimestamp(ldt);
                        valuteList.add(curr);
                    }
                }
            }

            // ... (Ваша дальнейшая логика с циклом по Enum) ...
            return valuteList;

        } catch (Exception e) {
            throw new RuntimeException("Ошибка десериализации ответа ЦБ", e);
        }
    }
}
