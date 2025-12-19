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
public class Summary implements DateTime {

    public Summary() {
    }

    public void salesReport(String category) {
        int counter = 0;

        // get total number of menu
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                counter++;
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (counter == 0) {
            System.out.println("No menu or sales found.");
            return;
        }

        // get qty of each itemCode
        String[] itemCodeList = new String[counter];
        String[] descriptionList = new String[counter];
        String[] categoryList = new String[counter];
        double[] priceList = new double[counter];
        int[] qtyList = new int[counter];
        int i = 0;

        try {
            BufferedReader reader1 = new BufferedReader(new FileReader("menu.txt"));
            BufferedReader reader2 = new BufferedReader(new FileReader("orderdetails.txt"));
            String line;

            while ((line = reader1.readLine()) != null) {
                String[] list = line.split("#");
                itemCodeList[i] = list[0];
                descriptionList[i] = list[1];
                categoryList[i] = list[2];
                priceList[i] = Double.parseDouble(list[4]);
                i++;
            }

            while ((line = reader2.readLine()) != null) {
                String[] list = line.split("#");
                for (int j = 0; j < counter; j++) {
                    if (itemCodeList[j].equals(list[1])) {
                        qtyList[j] += Integer.parseInt(list[2]);
                    }
                }
            }
            reader1.close();
            reader2.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // print the summary
        i = 0;
        double amount = 0;
        double subtotal = 0;
        System.out.println("--- Summary report ---");
        System.out.println("===============================================================================================================");
        System.out.println("Date generate: " + generateDate());
        System.out.println("Time generate: " + generateTime());
        System.out.println("===============================================================================================================");
        System.out.printf("%-5s %-15s %-30s %-15s %-10s %15s %15s\n", "No.", "Item Code", "Description", "Category", "Quantity", "Unit Price", "Amount");
        System.out.println("===============================================================================================================");
        if (category.equals("Food") == true) {
            for (int j = 0; j < counter; j++) {
                if (categoryList[j].equals(category) == true) {
                    amount = qtyList[j] * priceList[j];
                    subtotal += amount;
                    System.out.printf("%-5d %-15s %-30s %-15s %-10d %15.2f %15.2f\n",
                            i + 1, itemCodeList[j], descriptionList[j], categoryList[j], qtyList[j], priceList[j], amount);
                    i++;
                }
            }

        } else if (category.equals("Beverage") == true) {
            for (int j = 0; j < counter; j++) {
                if (categoryList[j].equals(category) == true) {
                    amount = qtyList[j] * priceList[j];
                    subtotal += amount;
                    System.out.printf("%-5d %-15s %-30s %-15s %-10d %15.2f %15.2f\n",
                            i + 1, itemCodeList[j], descriptionList[j], categoryList[j], qtyList[j], priceList[j], qtyList[j] * priceList[j]);
                    i++;
                }
            }

        } else {
            for (int j = 0; j < counter; j++) {
                amount = qtyList[j] * priceList[j];
                subtotal += amount;
                System.out.printf("%-5d %-15s %-30s %-15s %-10d %15.2f %15.2f\n",
                        j + 1, itemCodeList[j], descriptionList[j], categoryList[j], qtyList[j], priceList[j], qtyList[j] * priceList[j]);
            }
        }
        System.out.println("===============================================================================================================");
        System.out.printf("%98s %12.2f\n", "Subtotal: RM", subtotal);
        System.out.printf("%98s %12.2f\n", "Tax (6%): RM", subtotal * 0.06);
        System.out.printf("%98s %12.2f\n", "Total: RM", subtotal * 1.06);
        System.out.println("===============================================================================================================");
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
    
}
