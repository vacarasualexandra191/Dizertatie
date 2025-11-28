package com.finance.ed.educatie_financiara.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Embeddable
public class UnitPricePK implements Serializable {

    @Column(name = "price_date")
    private LocalDate priceDate;

    @Column(name = "investment_fund_id")
    private UUID investmentFundId ;


}
