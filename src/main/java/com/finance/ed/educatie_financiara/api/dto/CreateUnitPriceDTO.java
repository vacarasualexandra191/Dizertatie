package com.finance.ed.educatie_financiara.api.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Data
public class CreateUnitPriceDTO implements Serializable{

    private LocalDate priceDate;
    private UUID investmentFund;
    private Double price;
}
