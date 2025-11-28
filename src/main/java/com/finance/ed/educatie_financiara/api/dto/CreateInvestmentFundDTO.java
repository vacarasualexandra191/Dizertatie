package com.finance.ed.educatie_financiara.api.dto;

import lombok.Data;

import java.io.Serializable;
@Data
public class CreateInvestmentFundDTO implements Serializable {

    private String name;
    private String type;
    private Double price;
}
