package com.hdfc.bank.models;

public abstract class Loan {
    private final int loanId;
    protected String customerName;
    protected double loanAmount;
    public static final String BANK_NAME = "HDFC Life";

    // Constructor
    public Loan(int loanId, String customerName, double loanAmount) {
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEMI();

    public void printDetails() {
        System.out.println("Loan ID: " + loanId + " | Customer: " + customerName + " | Bank: " + BANK_NAME);
    }

    @Override
    public String toString() {
        return "Loan{" +
                "loanId=" + loanId +
                ", customerName='" + customerName + '\'' +
                ", loanAmount=" + loanAmount +
                '}';
    }
}
