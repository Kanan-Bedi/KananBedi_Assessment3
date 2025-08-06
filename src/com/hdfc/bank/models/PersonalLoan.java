package com.hdfc.bank.models;

public class PersonalLoan extends Loan {
    private String purpose;

    public PersonalLoan(int loanId, String customerName, double loanAmount, String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        return loanAmount * 0.015;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Type: PersonalLoan | Purpose: " + purpose + " | EMI: " + calculateEMI());
    }

    public void applyInsurance() {
        System.out.println("Applying default Personal Loan insurance");
    }

    public void applyInsurance(String planName) {
        System.out.println("Applying Personal Loan insurance plan: " + planName);
    }
}
