package com.loanengine;

public class Applicant{
    int age;
    double income;
    double emi;
    int score;
    String employment;
    int loans;

    public Applicant(int age,double income,double emi,int score,String employment,int loans){
        this.age=age;
        this.income=income;
        this.emi=emi;
        this.score=score;
        this.employment=employment;
        this.loans=loans;
    }
}
