package com.insurance;

public class TravelPolicy extends Policy {

    private double tripCost;
    private int days;

    public TravelPolicy(String number,PolicyStatus status,double tripCost,int days) {
        super(number, status);
        if (tripCost<=0||days<=0) {
            throw new IllegalArgumentException("Invalid travel details");
        }

        this.tripCost=tripCost;
        this.days=days;
    }
    @Override
    public double calculatePremium(){
        return (tripCost*0.03)+(days*100);
    }
}