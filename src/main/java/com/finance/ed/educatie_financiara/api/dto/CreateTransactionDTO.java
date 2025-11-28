package com.finance.ed.educatie_financiara.api.dto;

import java.io.Serializable;
import java.util.UUID;

public class CreateTransactionDTO implements Serializable {

    private UUID userId;
    private UUID investmentFundId;
    private Double units;
}
