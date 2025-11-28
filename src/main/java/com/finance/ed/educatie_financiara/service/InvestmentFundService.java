package com.finance.ed.educatie_financiara.service;

import com.finance.ed.educatie_financiara.api.dto.CreateInvestmentFundDTO;
import com.finance.ed.educatie_financiara.domain.InvestmentFund;
import com.finance.ed.educatie_financiara.dto.InvestmentFundDTO;
import com.finance.ed.educatie_financiara.mapper.InvestmentFundMapper;
import com.finance.ed.educatie_financiara.repository.InvestmentFundRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvestmentFundService {


    private final InvestmentFundRepository investmentFundRepository;
    private final InvestmentFundMapper investmentFundMapper;


    public List<InvestmentFundDTO> getAllFunds() {

        List<InvestmentFundDTO>  result = new LinkedList<>();
        List<InvestmentFund> investmentFundsEntities = investmentFundRepository.findAllOrdered();


        for (InvestmentFund entity:investmentFundsEntities) {
            InvestmentFundDTO  dto = investmentFundMapper.toDTO(entity);
            result.add(dto);
        }
        return result;
    }

    public void createInvestmentFund(CreateInvestmentFundDTO createInvestmentFundDTO){

        InvestmentFund investmentFund = new InvestmentFund();
        investmentFund.setId(UUID.randomUUID());
        investmentFund.setName(createInvestmentFundDTO.getName());
        investmentFund.setType(createInvestmentFundDTO.getType());

        investmentFundRepository.save(investmentFund);
    }


}
