package com.finance.ed.educatie_financiara.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "unit_price")
@Data
public class UnitPrice {

    @EmbeddedId
    private UnitPricePK pk;

    @Column(name = "price")
    private Double price;


}
