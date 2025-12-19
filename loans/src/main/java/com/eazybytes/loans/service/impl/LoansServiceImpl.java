package com.eazybytes.loans.service.impl;

import com.eazybytes.loans.constants.LoansConstants;
import com.eazybytes.loans.dto.LoansDto;
import com.eazybytes.loans.entity.Loans;
import com.eazybytes.loans.exception.LoanAlreadyExistsException;
import com.eazybytes.loans.exception.ResourceNotFoundException;
import com.eazybytes.loans.mapper.LoanMapper;
import com.eazybytes.loans.repository.LoansRepository;
import com.eazybytes.loans.service.ILoansService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class LoansServiceImpl implements ILoansService {

    private LoansRepository loansRepository;

    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loans> loans=loansRepository.findByMobileNumber(mobileNumber);
        if(loans.isPresent())
            throw new LoanAlreadyExistsException("Loan with the mobile number already exists: "+mobileNumber);
        loansRepository.save(createNewLoan(mobileNumber));
    }

    public Loans createNewLoan(String mobileNumber){
        Loans loans=new Loans();
        long randomNumber=100000000000L + new Random().nextInt(900000000);
        loans.setLoanNumber(Long.toString(randomNumber));
        loans.setLoanType(LoansConstants.HOME_LOAN);
        loans.setTotalLoan(LoansConstants.NEW_LOAN_LIMIT);
        loans.setAmountPaid(0);
        loans.setOutstandingAmount(LoansConstants.NEW_LOAN_LIMIT);
        loans.setMobileNumber(mobileNumber);
        return loans;
    }

    @Override
    public LoansDto fetchLoan(String mobileNumber) {
        Loans loan=loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Loans","Mobile Number",mobileNumber)
        );
        return LoanMapper.mapToLoanDto(loan, new LoansDto());
    }

    @Override
    public boolean updateLoan(LoansDto loansDto) {
        Loans loan=loansRepository.findByMobileNumber(loansDto.getMobileNumber()).orElseThrow(
                ()-> new ResourceNotFoundException("Loans","Mobile Number",loansDto.getMobileNumber())
        );
        LoanMapper.mapToLoans(loansDto,loan);
        loansRepository.save(loan);
        return true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loans loan=loansRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Loans","Mobile Number",mobileNumber)
        );
        loansRepository.deleteById(loan.getLoanId());
        return true;
    }

}
