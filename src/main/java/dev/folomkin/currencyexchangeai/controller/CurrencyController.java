package dev.folomkin.currencyexchangeai.controller;


import dev.folomkin.currencyexchangeai.domain.dto.Money;
import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;
import dev.folomkin.currencyexchangeai.service.CurrencyService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CurrencyController {

    private final CurrencyService service;

    public CurrencyController(CurrencyService service) {
        this.service = service;
    }


    //-> Загрузка списка валюты в БД
    @GetMapping("/get-valutes")
    public List<CurrencyEntity> getCurrencies() {
        return service.saveValute();
    }

    //-> Конвертация валюты
    @PostMapping("/convert")
    public BigDecimal convert( @RequestBody Money money) {
        return service.convert(money);
    }
}
