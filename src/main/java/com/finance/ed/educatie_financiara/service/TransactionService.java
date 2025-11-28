package com.finance.ed.educatie_financiara.service;

import com.finance.ed.educatie_financiara.api.dto.CreateTransactionDTO;
import com.finance.ed.educatie_financiara.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionService {


    private final TransactionRepository transactionRepository;

    public void createTransaction(CreateTransactionDTO createTransactionDTO){


    }


}
