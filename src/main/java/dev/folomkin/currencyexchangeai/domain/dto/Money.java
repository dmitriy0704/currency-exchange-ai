package dev.folomkin.currencyexchangeai.domain.dto;

import dev.folomkin.currencyexchangeai.domain.entity.CharCode;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;


@Schema(description = "Форма конвертации валюты в рубли")
public record Money(
        CharCode charCode,
        BigDecimal amount) {
}
