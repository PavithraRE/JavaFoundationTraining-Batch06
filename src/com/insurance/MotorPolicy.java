package com.insurance;

public class MotorPolicy extends Policy {

    private double vehicleValue;
    private int vehicleAge;
    public MotorPolicy(String number,PolicyStatus status,double vehicleValue,int vehicleAge) {
        super(number,status);

        if (vehicleValue<=0||vehicleAge<0){
            throw new IllegalArgumentException("Invalid vehicle details");
        }
        this.vehicleValue=vehicleValue;
        this.vehicleAge=vehicleAge;
    }
    @Override
    public double calculatePremium(){
        return (vehicleValue*0.05)+(vehicleAge*500);
    }
}