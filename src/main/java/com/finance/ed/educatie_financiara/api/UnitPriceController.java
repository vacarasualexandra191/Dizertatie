package com.finance.ed.educatie_financiara.api;

import com.finance.ed.educatie_financiara.api.dto.CreateUnitPriceDTO;
import com.finance.ed.educatie_financiara.api.dto.CreateUserDTO;
import com.finance.ed.educatie_financiara.domain.UnitPrice;
import com.finance.ed.educatie_financiara.service.UnitPriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/unit-price")
public class UnitPriceController {


    private final UnitPriceService unitPriceService;

    @PostMapping
    public void createUnitPrice(@RequestBody CreateUnitPriceDTO requestDTO){

        unitPriceService.createUnitPrice(requestDTO);
    }

}
