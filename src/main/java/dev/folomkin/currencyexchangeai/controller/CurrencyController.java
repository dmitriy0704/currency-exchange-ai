package dev.folomkin.currencyexchangeai.controller;


import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;
import dev.folomkin.currencyexchangeai.service.CurrencyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CurrencyController {

    private final CurrencyService service;

    public CurrencyController(CurrencyService service) {
        this.service = service;
    }


    @GetMapping("/get-valutes")
    public List<CurrencyEntity> getCurrencies() {
        return service.saveValute();
    }
}
