package com.finance.ed.educatie_financiara.service;

import com.finance.ed.educatie_financiara.api.dto.CreateUnitPriceDTO;
import com.finance.ed.educatie_financiara.domain.UnitPrice;
import com.finance.ed.educatie_financiara.domain.UnitPricePK;
import com.finance.ed.educatie_financiara.dto.UnitPriceDTO;
import com.finance.ed.educatie_financiara.repository.UnitPriceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor

public class UnitPriceService {

    private final UnitPriceRepository unitPriceRepository;


    public void createUnitPrice(CreateUnitPriceDTO createUnitPriceDTO){

        UnitPricePK pk = new UnitPricePK();
        pk.setPriceDate(createUnitPriceDTO.getPriceDate());
        pk.setInvestmentFundId(createUnitPriceDTO.getInvestmentFund());

        UnitPrice unitPrice = new UnitPrice();
        unitPrice.setPk(pk);
        unitPrice.setPrice(createUnitPriceDTO.getPrice());

        unitPriceRepository.save(unitPrice);


    }

    public void saveUnitPrice(UnitPriceDTO unitPriceDTO){

        UnitPricePK pk = new UnitPricePK();
        pk.setPriceDate(unitPriceDTO.getPriceDate());
        pk.setInvestmentFundId(unitPriceDTO.getInvestmentFund());

        UnitPrice unitPrice = new UnitPrice();
        unitPrice.setPk(pk);
        unitPrice.setPrice(unitPriceDTO.getPrice());

        unitPriceRepository.save(unitPrice);

    }


}
