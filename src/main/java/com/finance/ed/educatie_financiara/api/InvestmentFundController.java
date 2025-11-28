package com.finance.ed.educatie_financiara.api;

import com.finance.ed.educatie_financiara.api.dto.CreateInvestmentFundDTO;
import com.finance.ed.educatie_financiara.domain.InvestmentFund;
import com.finance.ed.educatie_financiara.dto.InvestmentFundDTO;
import com.finance.ed.educatie_financiara.service.InvestmentFundService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/investment-fund")

public class InvestmentFundController {

    private final InvestmentFundService investmentFundService;

    @GetMapping
    public List<InvestmentFundDTO> getAllFunds() {
        return investmentFundService.getAllFunds();
    }

    @PostMapping
    public void createInvestmentFund(@RequestBody CreateInvestmentFundDTO investmentFundDTO){

        investmentFundService.createInvestmentFund(investmentFundDTO);

    }
}
