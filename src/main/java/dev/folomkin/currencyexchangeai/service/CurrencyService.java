package dev.folomkin.currencyexchangeai.service;


import dev.folomkin.currencyexchangeai.domain.dto.Money;
import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;
import dev.folomkin.currencyexchangeai.integreation.Integration;
import dev.folomkin.currencyexchangeai.repository.CurrencyRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;



@Slf4j
@Service
public class CurrencyService {


    private final CurrencyRepository repository;

    private final Integration integration;



    public CurrencyService(
            CurrencyRepository repository,
            Integration integration) {
        this.repository = repository;
        this.integration = integration;
    }


    public List<CurrencyEntity> saveValute(){
        List<CurrencyEntity> currencyEntities = integration.externalRequest();
        repository.saveAll(currencyEntities);
        return currencyEntities;
    }


    public BigDecimal convert(Money money) {

        // Валидация входного объекта:
        validateMoney(money);

        // Валюта получается из ЦБ и сохраняется в другом методе,
        // в этом приходит валюта уже из БД.
        CurrencyEntity curr = getCurrencyByCharCode(money);

        BigDecimal course = curr.getValue();
        BigDecimal nominal = BigDecimal.valueOf(curr.getNominal());

        //-> Формула: (Количество * Курс) / Номинал
        return money.amount().multiply(course)
                .divide(nominal, 2, RoundingMode.HALF_UP);
    }

    private void validateMoney(Money money) {
        if (money == null) {
            throw new IllegalArgumentException("Объект Money не может быть null");
        }
        if (money.charCode() == null || money.charCode().name().isBlank()) {
            throw new IllegalArgumentException("Код валюты не может быть пустым");
        }
        if (money.amount() == null || money.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма перевода должна быть больше нуля");
        }
    }

    private CurrencyEntity getCurrencyByCharCode(Money money) {
        String moneyCharCode = money.charCode().name().toUpperCase();
        return repository
                .findByCharCode(moneyCharCode)
                .orElseGet(() -> {
                    log.info("Валюта есть в enum, но в БД еще не загружена");
                    integration.externalRequest();
                    return repository.findByCharCode(moneyCharCode).orElseThrow(() ->
                            new IllegalArgumentException("После загрузки курсов валюта не была найдена")
                    );
                });
    }


}
