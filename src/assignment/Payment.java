/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 *
 * @author Yong
 */
public abstract class Payment implements IdGenerator, DateTime {
    private String paymentID;
    private String orderID;
    private double amount;
    private String paymentDate;
    private String paymentTime;
    
    protected Payment() {
        //
    }
    
    protected Payment(String orderID, double amount) {
        this.paymentID = generateID();
        this.orderID = orderID;
        this.amount = amount;
        this.paymentDate = generateDate();
        this.paymentTime = generateTime();
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public String getOrderID() {
        return orderID;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentTime() {
        return paymentTime;
    }

    public void setPaymentTime(String paymentTime) {
        this.paymentTime = paymentTime;
    }
    
    // Methods
    public abstract void processPayment(String orderID, String part);
    
    public String generateID() {
        int id = 1001;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("payment.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                String numberPart = list[0].substring(1);
                id = Integer.parseInt(numberPart) + 1;
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return "P" + id;
    }
    
    @Override
    public String generateDate() {
        Date date = Calendar.getInstance().getTime();  
        DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");  
        return dateFormat.format(date);
    }
    
    @Override
    public String generateTime() {
        Date date = Calendar.getInstance().getTime();  
        DateFormat dateFormat = new SimpleDateFormat("hh:mm:ss");  
        return dateFormat.format(date);
    }

    @Override
    public String toString() {
        return paymentID + "#" + orderID + "#" + amount + "#" + paymentDate + "#" + paymentTime;
    }

    
}
