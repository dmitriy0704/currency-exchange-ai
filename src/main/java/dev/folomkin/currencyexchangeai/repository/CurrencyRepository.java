package dev.folomkin.currencyexchangeai.repository;

import dev.folomkin.currencyexchangeai.domain.entity.CurrencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CurrencyRepository extends JpaRepository<CurrencyEntity, Long> {

    Optional<CurrencyEntity> findByCharCode(String charCode);

}
