package com.finance.ed.educatie_financiara.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.UUID;

@Data
public class InvestmentFundDTO implements Serializable {

    private UUID id;
    private String name;
    private String type;
}
