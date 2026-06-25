package dev.folomkin.currencyexchangeai.repository;

import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyRepository extends JpaRepository<CurrencyEntity, Long> {
}
