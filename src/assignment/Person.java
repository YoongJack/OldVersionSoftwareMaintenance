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
import java.util.Date;

/**
 *
 * @author Yong
 */
public class Person {

    private String name;
    private String DOB;
    private String telNo;
    private Address address;

    public Person() {
        //
    }

    public Person(String telNo, String name, String DOB) {
        this.telNo = telNo;
        this.name = name;
        this.DOB = DOB;
    }

    public Person(String telNo, String name, String DOB, Address address) {
        this.telNo = telNo;
        this.name = name;
        this.DOB = DOB;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDOB() {
        return DOB;
    }

    public void setDOB(String DOB) {
        this.DOB = DOB;
    }

    public String getTelNo() {
        return telNo;
    }

    public void setTelNo(String telNo) {
        this.telNo = telNo;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // Methods
    public boolean regPersonVal(String telNo) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("person.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (telNo.equals(list[0]) == true) {
                    reader.close();
                    return false;
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }

    public void profilePersonal(String telNo) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("person.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (telNo.equals(list[0]) == true) {
                    setTelNo(list[0]);
                    setName(list[1]);
                    setDOB(list[2]);
                    String[] addr = list[3].split("%");
                    address = new Address(addr[0], addr[1], addr[2], addr[3], addr[4]);
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("-Personal Details-");
        System.out.println("Name : " + getName());
        System.out.println("Date Of Birth : " + getDOB());
        System.out.println("Address : " + address.getFullAddress());
    }

    public void newPersonal(String telNo, String field, String newInput) {
        try {
            File originalFile = new File("person.txt");
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(telNo) == true) {
                    if (field.equals("name") == true) {
                        list[1] = newInput;
                    } else if (field.equals("address") == true) {
                        list[3] = newInput;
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

    public boolean nameVal(String name) {
        String regex = "[a-zA-Z ]+";

        if (name.matches(regex) == true) {
            return true;
        }

        System.out.println("*** Invalid name. Alphabets only. ***\n");
        return false;
    }

    public boolean DOBVal(String DOB) {
        String regex = "\\d{2}-\\d{2}-\\d{4}";
        String[] date = {};

        if (DOB.length() == 10) {
            if (DOB.matches(regex) == true) {
                date = DOB.split("-");
                int day = Integer.parseInt(date[0]);
                int month = Integer.parseInt(date[1]);
                int year = Integer.parseInt(date[2]);
                if (day < 1 || day > 31) {
                    System.out.println("*** Invalid day. (Eg. 1-31) ***\n");
                    return false;
                } else if (month < 1 || month > 12) {
                    System.out.println("***Invalid month. (Eg. 1-12) ***\n");
                    return false;
                } else if (year < 1900 || year > 2022) {
                    System.out.println("***Invalid year. (Eg. 1900-2022) ***\n");
                    return false;
                }
                return true;
            } else {
                System.out.println("***Invalid date format. (Eg. 31-01-2000) ***\n");
                return false;
            }
        } else {
            System.out.println("***Invalid date format. (Eg. 31-01-2000) ***\n");
            return false;
        }
    }

    public boolean telNoVal(String telNo) {
        String regex = "\\d{3}-\\d{7,8}";

        if (telNo.length() == 11 || telNo.length() == 12) {
            if (telNo.matches(regex) == true) {
                return true;
            }
        }
        System.out.println("*** Invalid phone number. (Eg. 012-3456789) ***\n");
        return false;
    }

    @Override
    public String toString() {
        return telNo + "#" + name + "#" + DOB + "#" + address;
    }

}
