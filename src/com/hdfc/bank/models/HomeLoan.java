package com.hdfc.bank.models;

public class HomeLoan extends Loan {
    private String propertyAddress;

    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        return loanAmount * 0.01;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Type: HomeLoan | Property: " + propertyAddress + " | EMI: " + calculateEMI());
    }

    // Method Overloading – applyInsurance
    public void applyInsurance() {
        System.out.println("Applying default Home Loan insurance");
    }

    public void applyInsurance(double amount) {
        System.out.println("Applying Home Loan insurance for amount: " + amount);
    }
}
