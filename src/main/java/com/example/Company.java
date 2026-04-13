package com.example;

public class Company {
    String name;
    double revenue;
    double salaries;
    double rent;
    double tools;

    public Company(String a1, double a2, double a3, double a4, double a5){
        name = a1;
        revenue = a2;
        salaries = a3;
        rent = a4;
        tools = a5;
    }

    public double totalCost(){
        return salaries + rent + tools;
    }

    public double profit(){
        return revenue - totalCost();
    }

    public boolean profitable(){
        return profit() > 0;
    }

    public boolean canOperate(){
        return revenue >= totalCost();
    }

    public String getName(){
        return name;
    }

    public double getRevenue(){
        return revenue;
    }

}