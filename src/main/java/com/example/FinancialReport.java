package com.example;

public class FinancialReport{
    public static void Report(Company argument){
        System.out.println("===== company ========== ");
        System.out.println("Company: " + argument.getName());
        System.out.println("Revenue: " + argument.getRevenue());
        System.out.println("Total cost: " + argument.totalCost());
        System.out.println("Profit: " + argument.profit());
        System.out.println("Profitable: " + argument.profitable());
        System.out.println("Can operate: " + argument.canOperate());
    }
}