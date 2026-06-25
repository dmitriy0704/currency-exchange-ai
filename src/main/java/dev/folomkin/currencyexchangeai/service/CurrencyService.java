package dev.folomkin.currencyexchangeai.service;


import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;
import dev.folomkin.currencyexchangeai.integreation.Integration;
import dev.folomkin.currencyexchangeai.repository.CurrencyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyService {


    private final CurrencyRepository currencyRepository;

    private final Integration integration;

    public CurrencyService(
            CurrencyRepository currencyRepository,
            Integration integration) {
        this.currencyRepository = currencyRepository;
        this.integration = integration;
    }


    public List<CurrencyEntity> saveValute(){
        List<CurrencyEntity> currencyEntities = integration.externalRequest();
        currencyRepository.saveAll(currencyEntities);
        return currencyEntities;
    }

}
