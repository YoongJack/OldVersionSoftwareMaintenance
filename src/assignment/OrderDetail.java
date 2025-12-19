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

/**
 *
 * @author Yong
 */
public class OrderDetail {

    private String detailsID;
    private String itemCode;
    private int quantity;

    public OrderDetail() {
    }

    public OrderDetail(String detailsID, String itemCode, int quantity) {
        this.detailsID = detailsID;
        this.itemCode = itemCode;
        this.quantity = quantity;
    }

    public String getDetailsID() {
        return detailsID;
    }

    public void setDetailsID(String detailsID) {
        this.detailsID = detailsID;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Methods
    public String[] initialization(int counter) {
        int id = generateIdNum();
        int i = 0;
        String[] idArr = new String[counter];

        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            BufferedWriter writer = new BufferedWriter(new FileWriter("orderdetails.txt", true));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] menuList = line.split("#");
                if (Integer.parseInt(menuList[3]) != 0) {
                    detailsID = "D" + id++;
                    idArr[i++] = detailsID;
                    OrderDetail detail = new OrderDetail(detailsID, menuList[0], 0);
                    writer.write(detail.toString());
                    writer.newLine();
                }
            }

            reader.close();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return idArr;
    }

    public void updateDetails(String orderID, String itemCode, int qty) {
        int count = 0;
        int i = 0;
        int c = 0;

        //count how many records
        try {
            BufferedReader reader4 = new BufferedReader(new FileReader("orderdetails.txt"));
            String line4;

            while ((line4 = reader4.readLine()) != null) {
                count++;
            }
            reader4.close();

            String[] newRecords = new String[count];

            //store records into a string array
            try {
                BufferedReader reader3 = new BufferedReader(new FileReader("orderdetails.txt"));
                String line3;
                String[] detailsRecord = new String[count];

                while ((line3 = reader3.readLine()) != null) {
                    detailsRecord[c] = line3;
                    c++;
                }
                reader3.close();

                try {
                    BufferedReader reader2 = new BufferedReader(new FileReader("order.txt"));
                    String line;

                    while ((line = reader2.readLine()) != null) {
                        String[] orderList = line.split("#");

                        //link orderID
                        if (orderList[0].equals(orderID)) {

                            //store detailsIDs
                            String[] detailsIDs = orderList[2].split("%");

                            //store the records to new records
                            for (int j = 0; j < detailsRecord.length; j++) {
                                String[] storeDetails = detailsRecord[j].split("#");
                                newRecords[j] = storeDetails[0] + "#" + storeDetails[1] + "#" + storeDetails[2];
                            }

                            //check detailsID in each records with the detailsID of the order that user want to edit
                            for (int j = 0; j < detailsRecord.length; j++) {
                                String[] storeDetails = detailsRecord[j].split("#");

                                for (int k = 0; k < detailsIDs.length; k++) {

                                    //check whether same detailsID
                                    if (detailsIDs[k].equals(storeDetails[0])) {

                                        //check whether user want to edit for this item
                                        if (storeDetails[1].equals(itemCode)) {
                                            newRecords[j] = storeDetails[0] + "#" + storeDetails[1] + "#" + qty;
                                        }
                                    }
                                }
                            }
                            //write the new records into orderdetails text file
                            try {
                                BufferedWriter writer = new BufferedWriter(new FileWriter("orderdetails.txt"));
                                String line5;

                                for (int j = 0; j < newRecords.length; j++) {
                                    writer.write(newRecords[j] + "\n");
                                }

                                writer.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                    reader2.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    
    public void cancelQty(String[] idList) {
        boolean found = false;
        try {
            File originalFile = new File("orderdetails.txt");
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;

            while ((line = reader.readLine()) != null) {
                found = false;
                String[] detailsList = line.split("#");
                for (String id : idList) {
                    if (id.equals(detailsList[0]) == true) {
                        detailsList[2] = "0";

                        writer.write(String.join("#", detailsList));
                        writer.newLine();
                        found = true;
                    }

                }
                if (found != true) {
                    writer.write(line);
                    writer.newLine();
                }

            }
            reader.close();
            writer.close();

            originalFile.delete();
            tempFile.renameTo(originalFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean stockVal(int quantity) {
        if (quantity <= 0 || quantity > 99) {
            System.out.println("\n*** Invalid quantity. Please enter 1-99 only. ***");
            return false;
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] menuList = line.split("#");
                if (menuList[0].equals(this.itemCode)) {
                    this.quantity = Integer.parseInt(menuList[3]);
                    if (quantity <= this.quantity) {
                        reader.close();
                        return true;
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("\n*** Insufficient stock. You can only order up to " + this.quantity + " ***");
        return false;
    }

    public boolean itemCodeVal(String itemCode) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] menuList = line.split("#");
                this.itemCode = menuList[0];
                if (itemCode.equals(this.itemCode)) {
                    if (Integer.parseInt(menuList[3]) > 0) {
                        reader.close();
                        return true;
                    } else {
                        System.out.println("\n*** Item code not available! ***");
                        reader.close();
                        return false;
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("\n*** Item code not found! ***");
        return false;
    }

    public int generateIdNum() {
        int id = 1000;

        try {
            BufferedReader reader = new BufferedReader(new FileReader("orderdetails.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] menuList = line.split("#");
                id = Integer.parseInt(menuList[0].substring(1));
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return id + 1;
    }

    @Override
    public String toString() {
        return detailsID + "#" + itemCode + "#" + quantity;
    }

}
