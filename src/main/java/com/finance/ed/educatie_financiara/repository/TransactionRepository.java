package com.finance.ed.educatie_financiara.repository;


import com.finance.ed.educatie_financiara.domain.InvestmentFund;
import com.finance.ed.educatie_financiara.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<User, InvestmentFund> {

}
