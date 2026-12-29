package com.insurance;

public class HealthPolicy extends Policy{
    private double coverageAmount;
    private int age;
    public HealthPolicy(String number,PolicyStatus status,double coverageAmount,int age){
        super(number,status);
        if (coverageAmount<=0||age<=0){
            throw new IllegalArgumentException("Invalid health details");
        }
        this.coverageAmount=coverageAmount;
        this.age=age;
    }
    @Override
    public double calculatePremium(){
        return (coverageAmount*0.02)+(age*100);
    }
}