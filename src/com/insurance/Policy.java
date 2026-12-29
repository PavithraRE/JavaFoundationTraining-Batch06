package com.insurance;

public abstract class Policy implements Reportable{

    private String policyNumber;
    private PolicyStatus status;

    public Policy(String policyNumber,PolicyStatus status){

        if (policyNumber==null||policyNumber.trim().isEmpty()){
            throw new IllegalArgumentException("Policy number cannot be empty");
        }
        if (policyNumber.length()>20) {
            throw new IllegalArgumentException("Policy number is too long");
        }
        if (status==null){
            throw new IllegalArgumentException("Status cannot be null");
        }
        this.policyNumber=policyNumber;
        this.status=status;
    }

    public String getPolicyNumber(){
        return policyNumber;
    }
    public PolicyStatus getStatus(){
        return status;
    }

    public abstract double calculatePremium();

    @Override
    public String getReport(){
        return "Policy: "+policyNumber+" Status: "+status+" Premium: Rs. "+String.format("%.2f", calculatePremium());
    }
}