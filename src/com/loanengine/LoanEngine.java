package com.loanengine;

public class LoanEngine {
    public String getLoan(int score){
        return switch (Integer.valueOf(score)) {
            case Integer s when s>=750 -> "Premium Loa-8.5%";
            case Integer s when s>=700 -> "Standard Loan-10%";
            case Integer s when s>=650 -> "Basic Loan-12.5%";

            default->"Not Eligible";
        };
    }
    public String checkEligibility(Applicant a) {
        if (a.age<21||a.age>60) {
            return "Rejected";
        }
        if (a.emi>a.income *0.50) {
            return "Rejected";
        }
        if (a.score<650||a.score>900) {
            return "Rejected";
        }
        if (!a.employment.equalsIgnoreCase("Salaried")&& !a.employment.equalsIgnoreCase("Self-employed")) {
            return "Rejected";
        }
        if (a.loans>2) {
            return "Rejected";
        }
        return "Approved";
    }
    public boolean isValid(Applicant a) {
        if (a.age<0||a.income<=0||a.emi<0||a.score<300||a.score>900||a.loans<0) {
            return false;
        }
        return true;
    }
}
