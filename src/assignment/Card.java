/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

/**
 *
 * @author Yong
 */
public class Card extends Payment {

    private String cardHolder;
    private String cardNumber;
    private String type;

    public Card() {
        super(null, 0);
    }

    public Card(String cardHolder, String cardNumber, String type, String orderID, double amount) {
        super(orderID, amount);
        this.cardHolder = cardHolder;
        this.cardNumber = cardNumber;
        this.type = type;
    }

    public String getCardHolder() {
        return cardHolder;
    }

    public void setCardHolder(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    // Methods
    public boolean cardNoVal(String cardNo) {
        String regex = "\\d{16}";

        if (cardNo.matches(regex) == true) {
            return true;
        }

        System.out.println("\n*** Invalid card number! Card Number must be 16 digits only! ***\n");
        return false;
    }

    public boolean cardHolderVal(String cardHolder) {
        String regex = "^[A-Za-z ]{1,50}$";

        if (cardHolder.matches(regex) == true) {
            return true;
        }

        System.out.println("\n*** Invalid card holder name! Name must be alphabet only! ***\n");
        return false;
    }

    public void processPayment(String orderID, String part) {
        if (part.equals("header") == true) {
            System.out.println("\t\t\t\t\t      Lavish");
            System.out.println("============================================================================================================");
            System.out.print("Date : " + super.getPaymentDate());
            System.out.println("\t\t\t\t\t\t\t\t\t\tTime : " + super.getPaymentTime());
            System.out.println("============================================================================================================");

        } else if (part.equals("footer") == true) {
            System.out.println("Card Number : " + getCardNumber());
            System.out.println("Card Holder : " + getCardHolder());
            System.out.println("Card Type   : " + getType());
            System.out.println("============================================================================================================\n");
        }
    }

    @Override
    public String toString() {
//        return super.getPaymentID() + "#" + super.getOrderID() + "#" + cardNumber + "#" + cardHolder + "#" + type + "#" + super.getAmount() + "\n";
        return super.toString() + "#" + cardNumber + "#" + cardHolder + "#" + type;
    }

}
