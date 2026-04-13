package com.example;

public class Main {

    public static void main(String[] args) {
        Company obiekt_1 = new Company("BlueSoft", 40000, 22000, 5000, 3000);
        FinancialReport.Report(obiekt_1);

        Company obiekt_2 = new Company("RedHard", 20000, 22000, 5000, 3000);
        FinancialReport.Report(obiekt_2);
    }
}