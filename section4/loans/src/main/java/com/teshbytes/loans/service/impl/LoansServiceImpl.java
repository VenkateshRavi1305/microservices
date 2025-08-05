package com.teshbytes.loans.service.impl;

import com.teshbytes.loans.constant.LoansConstant;
import com.teshbytes.loans.dto.LoansDto;
import com.teshbytes.loans.entity.Loans;
import com.teshbytes.loans.exception.LoanAlreadyExistsException;
import com.teshbytes.loans.exception.ResourceNotFoundException;
import com.teshbytes.loans.mapper.LoansMapper;
import com.teshbytes.loans.repository.LoansRepository;
import com.teshbytes.loans.service.LoansService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;


@Service
@AllArgsConstructor
public class LoansServiceImpl implements LoansService {
    private LoansRepository loansRepository;

    @Override
    public void createLoan(String mobileNumber) {

        Optional<Loans> optionalLoans = loansRepository.findByMobileNumber(mobileNumber);

        if(optionalLoans.isPresent()){
            throw new LoanAlreadyExistsException("The loan already exists for the mobile number: " + mobileNumber);
        }

        loansRepository.save(createNewLoan(mobileNumber));

    }

    private Loans createNewLoan(String mobileNumber) {
        Loans newLoan = new Loans();
        newLoan.setMobileNumber(mobileNumber);

        long newLoanNumber = 100000000000L + new Random().nextInt(900000000);
        newLoan.setLoanNumber(Long.toString(newLoanNumber));
        newLoan.setLoanType(LoansConstant.HOME_LOAN);
        newLoan.setNetLoanAmount(LoansConstant.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoansConstant.NEW_LOAN_LIMIT);
        return newLoan;
    }

    @Override
    public LoansDto getLoanDetails(String mobileNumber) {

       Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(()-> new ResourceNotFoundException("Loan","Mobile Number", mobileNumber));

        return LoansMapper.mapToLoansDto(loans, new LoansDto());
    }

    @Override
    public boolean updateLoanDetails(LoansDto loansDto) {
        Loans loans = loansRepository.findByLoanNumber(loansDto.getLoanNumber()).orElseThrow(
                ()-> new ResourceNotFoundException("Loan", "Loan Number", loansDto.getLoanNumber()));
        LoansMapper.mapToLoans(loansDto, loans);
        loansRepository.save(loans);
        return true;
    }

    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loans loans = loansRepository.findByMobileNumber(mobileNumber).orElseThrow(()-> new ResourceNotFoundException(
                "Loan", "Mobile Number", mobileNumber
        ));
        loansRepository.deleteById(loans.getLoanId());
        return true;
    }
}
