package com.hdfc.bank.services;

import com.hdfc.bank.models.*;

public class LoanService {
    public void printEMIDetails(Loan loan) {
        double emi = loan.calculateEMI();
        System.out.println("Calculated EMI: " + emi);

        loan.printDetails();

        if (loan instanceof HomeLoan) {
            HomeLoan hl = (HomeLoan) loan;
            hl.applyInsurance(1000);
        } else if (loan instanceof PersonalLoan) {
            PersonalLoan pl = (PersonalLoan) loan;
            pl.applyInsurance("Premium Plan");
        }
    }
}
