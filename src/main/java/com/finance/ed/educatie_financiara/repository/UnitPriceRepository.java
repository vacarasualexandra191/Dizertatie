package com.finance.ed.educatie_financiara.repository;

import com.finance.ed.educatie_financiara.domain.UnitPrice;
import com.finance.ed.educatie_financiara.domain.UnitPricePK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;


@Repository
public interface UnitPriceRepository extends JpaRepository<UnitPrice, UnitPricePK> {

    @Query("select count(up) from UnitPrice up " +
            "where up.pk.investmentFundId = :investmentFundId and up.pk.priceDate = :priceDate")
    long countUnitPrices(UUID investmentFundId, LocalDate priceDate);
}
