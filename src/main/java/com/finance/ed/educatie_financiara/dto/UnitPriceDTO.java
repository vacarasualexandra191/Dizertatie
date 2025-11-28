package com.finance.ed.educatie_financiara.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Data
public class UnitPriceDTO implements Serializable {

    private LocalDate priceDate;
    private UUID investmentFund;
    private Double price;
}
