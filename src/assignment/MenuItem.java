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
public class MenuItem implements IdGenerator {

    private String itemCode;
    private String description;
    private String category;
    private int stock;
    private double price;

    public MenuItem() {
    }

    public MenuItem(String description, String category, int stock, double price) {
        this.itemCode = generateID();
        this.description = description;
        this.category = category;
        this.stock = stock;
        this.price = price;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayMenu(Object acc) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;
            int i = 0;
            if (acc instanceof Staff) {
                System.out.printf("%-15s %-30s %-15s %-10s %10s\n", "Item Code", "Description", "Category", "Stock", "Amount");
                System.out.println("=====================================================================================");
                while ((line = reader.readLine()) != null) {
                    String[] menuList = line.split("#");
                    System.out.printf("%-15s %-30s %-15s %-10s %10.2f\n", menuList[0], menuList[1], menuList[2], menuList[3], Double.parseDouble(menuList[4]));
                    ++i;
                }
                System.out.println("=====================================================================================");
                if (i == 0) {
                    System.out.println("No items listed.");
                } else if (i >= 1) {
                    System.out.println(i + " item(s) listed.");
                }

            } else if (acc instanceof Member) {
                System.out.printf("%-5s %-12s %-30s %-15s %10s\n", "No.", "Item Code", "Description", "Category", "Amount");
                System.out.println("============================================================================");
                while ((line = reader.readLine()) != null) {
                    String[] menuList = line.split("#");
                    if (Integer.parseInt(menuList[3]) > 0) {
                        System.out.printf("%-5d %-12s %-30s %-15s %10.2f\n", ++i, menuList[0], menuList[1], menuList[2], Double.parseDouble(menuList[4]));
                    }
                }
                System.out.println("============================================================================");
                if (i == 0) {
                    System.out.println("No item available.");
                } else if (i >= 1) {
                    System.out.println(i + " item(s) available.");
                }
            }
            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void editMenu(String itemCode, String field, String newInput) {
        try {
            File originalFile = new File("menu.txt");
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(itemCode) == true) {

                    if (field.equals("description") == true) {
                        list[1] = newInput;

                    } else if (field.equals("category") == true) {
                        list[2] = newInput;

                    } else if (field.equals("stock") == true) {
                        list[3] = newInput;

                    } else if (field.equals("price") == true) {
                        list[4] = newInput;
                    }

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

    public void deductStock(String orderID) {
        String[] detailsList = {};
        int i = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("order.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(orderID) == true) {
                    detailsList = list[2].split("%");
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        String[] itemCodeList = new String[detailsList.length];
        int[] orderQtyList = new int[detailsList.length];

        try {
            BufferedReader reader = new BufferedReader(new FileReader("orderdetails.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                for (String d : detailsList) {
                    if (list[0].equals(d) == true) {
                        itemCodeList[i] = list[1];
                        orderQtyList[i] = Integer.parseInt(list[2]);
                        i++;
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        boolean found = false;
        try {
            File originalFile = new File("menu.txt");
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;
            int currentStock = 0;
            while ((line = reader.readLine()) != null) {
                found = false;
                String[] list = line.split("#");
                for (int j = 0; j < itemCodeList.length; j++) {
                    if (list[0].equals(itemCodeList[j]) == true) {

                        currentStock = Integer.parseInt(list[3]);
                        list[3] = Integer.toString(currentStock - orderQtyList[j]);

                        writer.write(String.join("#", list));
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

    public boolean findID(Object o) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(((MenuItem) o).getItemCode()) == true) {
                    reader.close();
                    return true;
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean descriptionVal(String description) {
        String regex = "[a-zA-Z ]+";

        if (description.matches(regex) == true) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] menuList = line.split("#");
                    if (description.equals(menuList[1])) {
                        System.out.println("\n*** Item " + description + " already exist! ***");
                        reader.close();
                        return false;
                    }
                }
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("\n*** Invalid description. Alphabets only. ***");
            return false;
        }
        return true;
    }

    public void searchMenu(String term, Object o) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
            String line;
            int i = 0;
            System.out.printf("%-5s %-12s %-30s %-15s %10s\n", "No.", "Item Code", "Description", "Category", "Amount");
            System.out.println("============================================================================");
            while ((line = reader.readLine()) != null) {
                String[] menuList = line.split("#");
                if (o instanceof Member) {
                    if (Integer.parseInt(menuList[3]) > 0) {
                        for (String m : menuList) {
                            if ((m.toLowerCase()).contains(term.toLowerCase())) {
                                System.out.printf("%-5d %-12s %-30s %-15s %10.2f\n", ++i, menuList[0], menuList[1], menuList[2], Double.parseDouble(menuList[4]));
                                break;
                            }
                        }
                    }
                } else if (o instanceof Staff) {
                    for (String m : menuList) {
                        if ((m.toLowerCase()).contains(term.toLowerCase())) {
                            System.out.printf("%-5d %-12s %-30s %-15s %10.2f\n", ++i, menuList[0], menuList[1], menuList[2], Double.parseDouble(menuList[4]));
                            break;
                        }
                    }
                }
            }
            reader.close();
            System.out.println("============================================================================");
            if (i == 0) {
                System.out.println("Item not found.");
            } else if (i >= 1) {
                System.out.println(i + " item(s) found.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean stockVal(int stock) {
        if (stock >= 0) {
            return true;
        } else {
            System.out.println("\n*** Invalid number of stock. (eg. start from 0) ***");
            return false;
        }
    }

    public boolean priceVal(double price) {
        if (price > 0) {
            return true;
        } else {
            System.out.println("\n*** Invalid price. (eg. larger than 0) ***");
            return false;
        }
    }

    @Override
    public String generateID() {
        int id = 1001;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("menu.txt"));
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

        return "C" + id;
    }

    @Override
    public String toString() {
        return itemCode + "#" + description + "#" + category + "#" + stock + "#" + price;
    }

}
