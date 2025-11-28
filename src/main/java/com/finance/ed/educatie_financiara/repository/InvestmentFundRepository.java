package com.finance.ed.educatie_financiara.repository;

import com.finance.ed.educatie_financiara.domain.InvestmentFund;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface InvestmentFundRepository extends JpaRepository<InvestmentFund, UUID> {

    @Query("SELECT if  FROM InvestmentFund if ORDER BY if.name")
    List<InvestmentFund> findAllOrdered();


}
