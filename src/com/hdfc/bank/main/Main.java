package com.hdfc.bank.main;

import com.hdfc.bank.models.*;
import com.hdfc.bank.services.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Loan> loans = new ArrayList<>();

        loans.add(new HomeLoan(101, "Kanan", 1265000, "Mumbai"));
        loans.add(new PersonalLoan(102, "Kanan", 748700, "Vacation"));

        LoanService service = new LoanService();

        for (Loan loan : loans) {
            System.out.println(loan);
            service.printEMIDetails(loan);
            System.out.println();
        }
    }
}
