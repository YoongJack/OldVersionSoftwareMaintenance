/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

/**
 *
 * @author Yong
 */
public class Cash extends Payment {

    private double cashTendered;

    public Cash() {
        super(null, 0);
    }

    public Cash(double cashTendered, String orderID, double amount) {
        super(orderID, amount);
        this.cashTendered = cashTendered;
    }

    public double getCashTendered() {
        return cashTendered;
    }

    public void setCashTendered(double cashTendered) {
        this.cashTendered = cashTendered;
    }

    // Methods
    public boolean cashTenderedVal(double cashTendered, double billAmount) {
        String cash = Double.toString(cashTendered);
        String regex = "^(?:\\d{1,10}(?:\\.\\d{0,2})?)$";

        if (cash.matches(regex) == true) {
            if (cashTendered >= billAmount) {
                return true;
            } else {
                System.out.println("\n*** Insufficient cash tendered. ***");
                return false;
            }
        }

        System.out.println("\n*** Invalid cash tendered. Maximum 2 decimals. ***");
        return false;
    }

    @Override
    public void processPayment(String orderID, String part) {
        if (part.equals("header") == true) {
            System.out.println("\t\t\t\t\t\t      Lavish");
            System.out.println("============================================================================================================");
            System.out.print("Date : " + super.getPaymentDate());
            System.out.println("\t\t\t\t\t\t\t\t\t\tTime : " + super.getPaymentTime());
            System.out.println("============================================================================================================");

        } else if (part.equals("footer") == true) {
            System.out.printf("%92s %-2s%13.2f\n", "Cash Tendered:", "RM", getCashTendered());
            System.out.printf("%92s %-2s%13.2f\n", "Changes:", "RM", (getCashTendered() - getAmount()));
            System.out.println("============================================================================================================");
        }
    }

    @Override
    public String toString() {
//        return super.getPaymentID() + "#" + super.getOrderID() + "#" + cashTendered + "#" + super.getAmount() + "\n";
        return super.toString() + "#" + cashTendered;
    }

}
