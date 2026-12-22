package com.loanengine;
import java.util.Scanner;

public class Main{

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        LoanEngine engine=new LoanEngine();
        int approved=0;
        int limit=5;
        System.out.println("LOAN ELIGIBILITY ENGINE");
        for (int i=1;i<=10;i++){

            System.out.println("\nApplicant " + i);
            System.out.print("Enter age:");
            int age=sc.nextInt();
            System.out.print("Enter income:");
            double income=sc.nextDouble();
            System.out.print("Enter EMI:");
            double emi=sc.nextDouble();
            System.out.print("Enter credit score:");
            int score=sc.nextInt();
            System.out.print("Enter employment:");
            String employment=sc.next();
            System.out.print("Enter existing loans:");
            int loans=sc.nextInt();

            Applicant a=new Applicant(age,income,emi,score,employment,loans);

            if (!engine.isValid(a)){
                System.out.printf("%-5d %-8d %-10d %-10d %-12s%n",i,age,score,loans,"Invalid");
                continue;
            }
            String result=engine.checkEligibility(a);

            if (result.equals("Approved")) {
                approved++;
                System.out.println("Loan:" + engine.getLoan(score));
            }
            System.out.printf(" No: %d%n Age: %d%n Score: %d%n Loans: %d%n Decision: %s%n",i,age,score,loans,result);
            if (approved==limit) {
                System.out.println("\nDaily approval limit reached!");
                break;
            }
          }
        System.out.println("\nTotal Approved:" + approved);
        sc.close();
    }
}
