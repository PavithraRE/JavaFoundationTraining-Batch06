package com.insurance;

public class HomePolicy extends Policy{

    private double propertyValue;
    private double contentsValue;

    public HomePolicy(String number,PolicyStatus status,double propertyValue,double contentsValue){
        super(number,status);
        if (propertyValue<=0||contentsValue<0) {
            throw new IllegalArgumentException("Invalid home details");
        }

        this.propertyValue=propertyValue;
        this.contentsValue=contentsValue;
    }

    @Override
    public double calculatePremium() {
        return (propertyValue*0.01)+(contentsValue*0.005);
    }
}