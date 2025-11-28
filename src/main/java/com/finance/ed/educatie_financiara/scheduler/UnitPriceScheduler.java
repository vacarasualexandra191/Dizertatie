package com.finance.ed.educatie_financiara.scheduler;

import com.finance.ed.educatie_financiara.api.dto.CreateInvestmentFundDTO;
import com.finance.ed.educatie_financiara.domain.InvestmentFund;
import com.finance.ed.educatie_financiara.dto.UnitPriceDTO;
import com.finance.ed.educatie_financiara.repository.InvestmentFundRepository;
import com.finance.ed.educatie_financiara.repository.UnitPriceRepository;
import com.finance.ed.educatie_financiara.service.InvestmentFundService;
import com.finance.ed.educatie_financiara.service.UnitPriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Component
@RequiredArgsConstructor
public class UnitPriceScheduler {

    public final InvestmentFundRepository invFundRepository;
    public final UnitPriceRepository unitPriceRepository;
    private final UnitPriceService unitPriceService;
    private final InvestmentFundService investmentFundService;

    @Scheduled(cron = "0 * * * * *")
    public void createUnitPrices(){

        List<InvestmentFund> investmentFundslList = invFundRepository.findAllOrdered();
        LocalDate localDateNow = LocalDate.now();

            for (InvestmentFund fundEntity : investmentFundslList) {

                long countUnitPrices = unitPriceRepository.countUnitPrices(fundEntity.getId(), localDateNow);

                if(countUnitPrices == 0) {
                    UnitPriceDTO unitPriceDTO = new UnitPriceDTO();
                    unitPriceDTO.setPriceDate(LocalDate.now());
                    unitPriceDTO.setInvestmentFund(fundEntity.getId());
                    double value = ThreadLocalRandom.current().nextDouble(5.0, 10.0);
                    unitPriceDTO.setPrice(value);
                    unitPriceService.saveUnitPrice(unitPriceDTO);

                }
            }


    }

}
