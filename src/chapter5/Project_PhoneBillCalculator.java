package chapter5;

/*
 * Phone Bill Calculator
 * Calculate the final total of someone's cell phone bill.
 * Allow the operator to input the plan fee and the number of overage minutes.
 * Charge the user 0.25 for every minute they were over their plan, and 15% tax on te subtotal.
 * Create separate methos to calculate the tax, overage feed and final total.
 * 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
 * https://testautomationu.applitools.com/
 */


import java.sql.SQLOutput;
import java.util.Scanner;

public class Project_PhoneBillCalculator {

    static double charge = 0.25;
    static double tax = 0.15;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]){

        //Operator input
        System.out.println("Enter base cost of the plan :");
        double costOfPlan = scanner.nextDouble();

        System.out.println("Enter overage minutes :");
        double overageMinutes = scanner.nextDouble();

        scanner.close();


        //Calculations
        double planAndTax = getCalculatedTax(costOfPlan);

        double overageCost = getOverage(overageMinutes);

        //Print the bill

        printingTheForm(costOfPlan, overageCost, planAndTax);


    }

    public static double getCalculatedTax(double costOfPlan){
        double totalCostOfPlan = costOfPlan * tax;
        return totalCostOfPlan;
    }

    public static double getOverage(double overageMinutes){
        double totalOverageCost = overageMinutes * charge;
        return totalOverageCost;
    }

    public static void printingTheForm(double costOfPlan, double overageCost, double planAndTax ){
        System.out.println("Phone Bill Statement");
        System.out.println("Plan : $" + costOfPlan);
        System.out.println("Overage : $" + overageCost);
        System.out.println("Tax : $" + planAndTax);
        System.out.println("Total : $" + (costOfPlan+overageCost));

    }
}
