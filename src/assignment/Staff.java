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
public class Staff extends Account {

    private String staffID;
    private String position;

    // Constructor
    public Staff() {
        //
    }

    public Staff(String position, String telNo, String username, String password) {
        super(telNo, username, password);
        this.staffID = generateID();
        this.position = position;
    }

    // Getter and Setter
    public String getStaffID() {
        return staffID;
    }

    public void setStaffID(String staffID) {
        this.staffID = staffID;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    // Methods
    public boolean loginStaffVal(String username, String password) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("staff.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (username.equals(list[3]) == true) {
                    if (password.equals(list[4]) == true) {
                        if ("Active".equals(list[5]) == true) {
                            setStaffID(list[0]);
                            setPosition(list[1]);
                            super.setTelNo(list[2]);
                            super.setUsername(list[3]);
                            super.setPassword(list[4]);
                            super.setStatus(list[5]);
                            super.setDateCreated(list[6]);
                            super.setTimeCreated(list[7]);

                            reader.close();
                            return true;
                        } else {
                            System.out.println("***Account Disabled. ***\n");
                            reader.close();
                            return false;
                        }
                    } else {
                        System.out.println("*** Incorrect username or password. ***\n");
                        reader.close();
                        return false;
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("*** Incorrect username or password. ***\n");
        return false;
    }

    public void readStaff() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("staff.txt"));
            String line;
            System.out.printf("%-10s %-15s %-15s %-25s %-25s %-15s %-15s %-15s\n",
                    "StaffID", "Position", "Phone number", "Username", "Password", "Status", "Date Created", "Time Created");
            System.out.println("===========================================================================================================================================");
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                staffID = list[0];
                position = list[1];
                super.setTelNo(list[2]);
                super.setUsername(list[3]);
                super.setPassword(list[4]);
                super.setStatus(list[5]);
                super.setDateCreated(list[6]);
                super.setTimeCreated(list[7]);

                System.out.printf("%-10s %-15s %-15s %-25s %-25s %-15s %-15s %-15s\n",
                        getStaffID(), getPosition(), super.getTelNo(), super.getUsername(), super.getPassword(), super.getStatus(), super.getDateCreated(), super.getTimeCreated());

            }
            reader.close();
            System.out.println("===========================================================================================================================================");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void profileStaff(String staffID) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("staff.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (staffID.equals(list[0]) == true) {
                    setStaffID(list[0]);
                    setPosition(list[1]);
                    super.setTelNo(list[2]);
                    super.setUsername(list[3]);
                    super.setPassword(list[4]);
                    super.setStatus(list[5]);
                    super.setDateCreated(list[6]);
                    super.setTimeCreated(list[7]);
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("--- Account Details ---");
        System.out.println("Staff ID : " + getStaffID());
        System.out.println("Position : " + getPosition());
        System.out.println("Phone Number : " + super.getTelNo());
        System.out.println("Username : " + super.getUsername());
        System.out.println("Password : " + super.getPassword());
        System.out.println("Date Created : " + super.getDateCreated());
        System.out.println("Time Created : " + super.getTimeCreated());
    }

    public void editStaff(String staffID, String field, String newInput) {
        try {
            File originalFile = new File("staff.txt");
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(staffID) == true) {

                    if (field.equals("username") == true) {
                        list[3] = newInput;
                        
                    } else if (field.equals("password") == true) {
                        list[4] = newInput;
                        
                    } else if (field.equals("position") == true) {
                        list[1] = newInput;
                        
                    }else if (field.equals("status") == true) {
                        list[5] = newInput;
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

    public boolean usernameVal(String username) {
        return super.usernameVal(username, "staff.txt", 3);
    }

    @Override
    public String generateID() {
        int id = 1001;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("staff.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                String numberPart = list[0].substring(2);
                id = Integer.parseInt(numberPart) + 1;
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return "ST" + id;
    }

    @Override
    public String toString() {
        return staffID + "#" + position + "#" + super.toString();
    }
}
