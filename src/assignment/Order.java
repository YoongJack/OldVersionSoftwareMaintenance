/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author Yong
 */
public class Order implements IdGenerator, DateTime {

    private String orderID;
    private String memberID;
    private String[] detailsID;
    private String status;
    
    Scanner scanner = new Scanner(System.in);

    public Order() {
    }

    public Order(String memberID, String[] detailsID) {
        this.memberID = memberID;
        this.orderID = generateID();
        this.detailsID = detailsID;
        this.status = "Preparing";
    }

    public String getMemberID() {
        return memberID;
    }

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    public String getOrderID() {
        return orderID;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public String[] getDetailsID() {
        return detailsID;
    }

    public void setDetailsID(String[] detailsID) {
        this.detailsID = detailsID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    // Methods
    public void createOrder(String memberID) {
        int counter = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] menuList = line.split("#");
                if (Integer.parseInt(menuList[3]) != 0) {
                    counter++;
                }
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        OrderDetail details = new OrderDetail();
        String[] idArr = details.initialization(counter);
        Order order = new Order(memberID, idArr);
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("order.txt", true));

            writer.write(order.toString());

            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void editOrderStatus(String orderID, String status) {
        try {
            File originalFile = new File("order.txt");
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(orderID) == true) {
                    list[3] = status;

                    writer.write(String.join("#", list));
                    writer.newLine();

                } else {
                    writer.write(line);
                    writer.newLine();
                }
            }
            reader.close();
            writer.close();
            
            if (originalFile.delete() && tempFile.renameTo(originalFile)) {
                System.out.println("Modify successfully.");
            } else {
                System.out.println("\n*** Failed to modify. ***");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public boolean orderIdVal(String orderID) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(orderID)) {
                    reader.close();
                    return true;
                }
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("***Invalid input. Order ID does not exisis.***\n");
        return false;
    }

    public String getLatestID() {
        String id = null;
        String[] orderList = null;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                orderList = line.split("#");
            }

            id = orderList[0];

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return id;
    }

    public String[] getLatestDetails() {
        String[] detailsList = {};
        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] orderList = line.split("#");
                detailsList = orderList[2].split("%");
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return detailsList;
    }

    public String[] storeCart(String orderID) {
        String[] detailsID;
        int count = 0;
        double subtotal = 0;

        //count number of menu
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                count++;
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        String[] cart = new String[count];
        count = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] orderList = line.split("#");

                //match orderID
                if (orderList[0].equals(orderID)) {

                    //get detailsIDs
                    detailsID = orderList[2].split("%");
                    for (int i = 0; i < detailsID.length; i++) {
                        try {
                            BufferedReader reader1 = new BufferedReader(new FileReader("orderdetails.txt"));
                            String line1;

                            while ((line1 = reader1.readLine()) != null) {
                                String[] detailsList = line1.split("#");

                                //match detailsID
                                if (detailsList[0].equals(detailsID[i])) {

                                    //check quantity
                                    if (Integer.parseInt(detailsList[2]) != 0) {
                                        String[] storeMenuList = new String[3];
                                        try {
                                            BufferedReader reader2 = new BufferedReader(new FileReader("menu.txt"));
                                            String line2;

                                            while ((line2 = reader2.readLine()) != null) {
                                                String[] menuList = line2.split("#");
                                                if (menuList[0].equals(detailsList[1])) {
                                                    //for printing 
                                                    storeMenuList[0] = menuList[1];
                                                    storeMenuList[1] = menuList[2];
                                                    storeMenuList[2] = menuList[4];
                                                }
                                            }
                                            reader2.close();
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                        }
                                        cart[count] = detailsList[1] + "#" + storeMenuList[0] + "#" + storeMenuList[1] + "#" + detailsList[2] + "#" + storeMenuList[2] + "#" + ((Integer.parseInt(detailsList[2])) * (Double.parseDouble(storeMenuList[2])));
                                        count++;
                                    }
                                }
                            }
                            reader1.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        count = 0;

        //clear null string
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] != null) {
                count++;
            }
        }

        String[] retCart = new String[count];

        for (int i = 0; i < retCart.length; i++) {
            retCart[i] = cart[i];
        }

        return retCart;
    }

    public double calcSubtotal(String[] cart) {
        double subtotal = 0;

        for (int i = 0; i < cart.length; i++) {
            String[] cartDetails = cart[i].split("#");
            subtotal += Double.parseDouble(cartDetails[5]);
        }

        return subtotal;
    }

    public void displayCart(String[] cart, double subtotal) {
        System.out.printf("%-5s %-12s %-30s %-15s %10s %15s %15s\n", "No.", "Item Code", "Description", "Category", "Quantity", "Unit Price", "Amount");
        System.out.println("============================================================================================================");
        if (cart.length > 0) {
            for (int i = 0; i < cart.length; i++) {
                String[] cartDetails = cart[i].split("#");
                System.out.printf("%-5s %-12s %-30s %-15s %10s %15.2f %15.2f\n", (i + 1), cartDetails[0], cartDetails[1], cartDetails[2], cartDetails[3], Double.parseDouble(cartDetails[4]), Double.parseDouble(cartDetails[5]));
            }
                System.out.println("============================================================================================================");
                System.out.printf("%92s %-2s%13.2f\n", "Subtotal:", "RM", subtotal);
                System.out.printf("%92s %-2s%13.2f\n", "Tax (6%):", "RM", (subtotal * 0.06));
                System.out.printf("%92s %-2s%13.2f\n", "Total:", "RM", (subtotal * 1.06));
                System.out.println("============================================================================================================");
            
        } else {
            System.out.println("Empty cart.");
            System.out.println("============================================================================================================");
        }
    }

    public String[] orderIdHistory(String memberID) {
        String[] orderIds = new String[getNumOfOrder()];
        int i = 0;

        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] orderList = line.split("#");
                if (orderList[1].equals(memberID)) {
                    if (orderList[3].equals("Cancelled") == false) {
                        orderIds[i] = orderList[0];
                        i++;
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        i = 0;

        for (int j = 0; j < orderIds.length; j++) {
            if (orderIds[j] != null) {
                i++;
            }
        }

        String[] retOrderIds = new String[i];

        for (int j = 0; j < i; j++) {
            retOrderIds[j] = orderIds[j];
        }

        return retOrderIds;
    }

    public boolean orderIdHistoryVal(String[] orderIdHistory, String selOrderId) {
        for (int i = 0; i < orderIdHistory.length; i++) {
            if (orderIdHistory[i].equals(selOrderId)) {
                return true;
            }
        }

        System.out.println("\n*** Invalid OrderID ***");
        return false;
    }

    public void orderHistory(String selOrderId) {
        String paymentDetails = null;
        String type = null;

        try {
            BufferedReader reader = new BufferedReader(new FileReader("payment.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] paymentList = line.split("#");
                if (paymentList[1].equals(selOrderId)) {
                    paymentDetails = line;
                    //cash has 6 element and card has 8 element
                    if (paymentList.length == 6) {
                        type = "cash";
                    } else {
                        type = "card";
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] orderList = line.split("#");
                String[] paymentList = paymentDetails.split("#");
                if (orderList[0].equals(selOrderId)) {
                    String[] orderDetailsId = orderList[2].split("%");
                    System.out.println("\t\t\t\t\t\t      Lavish");
                    System.out.println("============================================================================================================");
                    System.out.println("Date : " + paymentList[3] + "\t\t\t\t\t\t\t\t\t     Time : " + paymentList[4]);
                    System.out.println("============================================================================================================");
                    displayCart(storeCart(selOrderId), calcSubtotal(storeCart(selOrderId)));
                    if (type.equals("cash")) {
                        System.out.printf("%92s %-2s%13.2f\n", "Cash Tendered:", "RM", Double.parseDouble(paymentList[5]));
                        System.out.printf("%92s %-2s%13.2f\n", "Changes:", "RM", (Double.parseDouble(paymentList[5])) - Double.parseDouble(paymentList[2]));
                        System.out.println("============================================================================================================");

                    } else {
                        System.out.println("Card Number : " + paymentList[5]);
                        System.out.println("Card Holder : " + paymentList[6]);
                        System.out.println("Card Type   : " + paymentList[7]);
                        System.out.println("============================================================================================================");

                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void readOrder() {
        int numOfOrder = getNumOfOrder();
        int i = 0;

        String[] orderIdList = new String[numOfOrder];
        String[] memberIdList = new String[numOfOrder];
        String[] paymentIdList = new String[numOfOrder];
        double[] amountList = new double[numOfOrder];
        String[] statusList = new String[numOfOrder];

        try {
            BufferedReader reader1 = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader1.readLine()) != null) {
                String[] orderList = line.split("#");
                orderIdList[i] = orderList[0];
                memberIdList[i] = orderList[1];
                statusList[i] = orderList[3];
                i++;
            }
            reader1.close();

            for (i = 0; i < numOfOrder; i++) {
                BufferedReader reader2 = new BufferedReader(new FileReader("payment.txt"));
                while ((line = reader2.readLine()) != null) {
                    String[] paymentList = line.split("#");
                    if (orderIdList[i].equals(paymentList[1]) == true) {
                        paymentIdList[i] = paymentList[0];
                        amountList[i] = Double.parseDouble(paymentList[2]);
                        break;
                    } else {
                        paymentIdList[i] = "-";
                        amountList[i] = 0;
                    }
                }
                reader2.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.printf("%-15s %-15s %-15s %15s %3s %-15s\n", "Order ID", "Member ID", "Payment ID", "Amount", "", "Status");
        System.out.println("=============================================================================");
        for (int j = 0; j < numOfOrder; j++) {
            System.out.printf("%-15s %-15s %-15s %15.2f %3s %-15s\n", orderIdList[j], memberIdList[j], paymentIdList[j], amountList[j], "", statusList[j]);
        }
        System.out.println("=============================================================================");
    }

    public int getNumOfOrder() {
        int numOfOrder = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                numOfOrder++;
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return numOfOrder;
    }

    @Override
    public String generateID() {
        int id = 1001;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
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

        return "S" + id;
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
        return orderID + "#" + memberID + "#" + String.join("%", detailsID) + "#" + status + "\n";
    }
}
