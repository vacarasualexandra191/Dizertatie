package com.finance.ed.educatie_financiara.mapper;

import com.finance.ed.educatie_financiara.api.dto.CreateUnitPriceDTO;
import com.finance.ed.educatie_financiara.domain.UnitPrice;
import com.finance.ed.educatie_financiara.domain.UnitPricePK;
import com.finance.ed.educatie_financiara.dto.UnitPriceDTO;
import org.springframework.stereotype.Component;


@Component
public class UnitPriceMapper implements Mapper<UnitPrice, UnitPriceDTO> {

    @Override
    public UnitPriceDTO toDTO(UnitPrice unitPrice) {

        UnitPriceDTO dto = new UnitPriceDTO();
        dto.setPriceDate(unitPrice.getPk().getPriceDate());
        dto.setInvestmentFund(unitPrice.getPk().getInvestmentFundId());
        dto.setPrice(unitPrice.getPrice());
        return dto;
    }

    @Override
    public UnitPrice toEntity(UnitPriceDTO dto) {
        UnitPricePK pk = new UnitPricePK();
        pk.setPriceDate(dto.getPriceDate());
        pk.setInvestmentFundId(dto.getInvestmentFund());

        UnitPrice entity = new UnitPrice();
        entity.setPk(pk);
        entity.setPrice(dto.getPrice());
        return entity;
    }
}

