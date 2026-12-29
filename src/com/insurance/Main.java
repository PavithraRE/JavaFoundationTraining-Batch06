package com.insurance;

public class Main {

    public static void main(String[] args){

        Policy[] policies={
                new MotorPolicy("M101",PolicyStatus.ACTIVE,500000,2),
                new MotorPolicy("M102",PolicyStatus.DRAFT,400000,3),
                new HealthPolicy("H101",PolicyStatus.ACTIVE,500000,25),
                new HealthPolicy("H102",PolicyStatus.LAPSED,300000,40),
                new TravelPolicy("T101",PolicyStatus.ACTIVE,100000,10),
                new TravelPolicy("T102",PolicyStatus.CANCELLED,80000,7),
                new HomePolicy("HM101",PolicyStatus.ACTIVE,3000000,500000),
                new HomePolicy("HM102",PolicyStatus.DRAFT,2000000,300000)
        };

        System.out.println("1.POLICY DETAILS");

        for (Policy p: policies){
            System.out.println(p.getReport());
        }

        int[][] monthlyPremiums={
                {1000,2000,3000},
                {1500,2500,3500},
                {1200,2200,3200}
        };

        System.out.println("\n2.2D ARRAY-REGION TOTALS");

        for (int i=0;i<monthlyPremiums.length; i++) {
            int total=0;

            for (int amount:monthlyPremiums[i]) {
                total+=amount;
            }

            System.out.println("Region"+(i+1)+":"+total);
        }

        int[][] branchPremiums = {{1000,2000},
                                {1500,2500,3500},
                               {1200,2200,3200,4200}
        };

        System.out.println("\n3.JAGGED ARRAY-BRANCH TOTALS");

        for (int i=0;i<branchPremiums.length;i++) {
            int total = 0;

            for (int amount:branchPremiums[i]){
                total+=amount;
            }

            System.out.println("Region"+(i+1)+": "+total);
        }

        Policy home=new HomePolicy("HM103",PolicyStatus.ACTIVE,4000000,600000);

        System.out.println("\n4.NEW HOME POLICY");
        System.out.println(home.getReport());
    }
}