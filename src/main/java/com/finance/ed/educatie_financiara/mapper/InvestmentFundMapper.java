package com.finance.ed.educatie_financiara.mapper;

import com.finance.ed.educatie_financiara.domain.InvestmentFund;
import com.finance.ed.educatie_financiara.dto.InvestmentFundDTO;
import org.springframework.stereotype.Component;

@Component
public class InvestmentFundMapper implements Mapper<InvestmentFund, InvestmentFundDTO>{

    @Override
    public InvestmentFundDTO toDTO(InvestmentFund investmentFund) {

        InvestmentFundDTO dto = new InvestmentFundDTO();
        dto.setId(investmentFund.getId());
        dto.setName(investmentFund.getName());
        dto.setType(investmentFund.getType());
        return dto;
    }

    @Override
    public InvestmentFund toEntity(InvestmentFundDTO investmentFundDTO) {
        return null;
    }
}
