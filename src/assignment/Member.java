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
public class Member extends Account {

    private String memberID;

    // Constructor
    public Member() {

    }

    public Member(String telNo, String username, String password) {
        super(telNo, username, password);
        this.memberID = generateID();
    }

    public String getMemberID() {
        return memberID;
    }

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    // Methods
    public boolean loginMemberVal(String username, String password) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("member.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (username.equals(list[2]) == true) {
                    if (password.equals(list[3]) == true) {
                        if ("Active".equals(list[4]) == true) {
                            setMemberID(list[0]);
                            super.setTelNo(list[1]);
                            super.setUsername(list[2]);
                            super.setPassword(list[3]);
                            super.setStatus(list[4]);
                            super.setDateCreated(list[5]);
                            super.setTimeCreated(list[6]);

                            reader.close();
                            return true;
                        } else {
                            System.out.println("*** Account disabled. ***\n");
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

    public void profileMember(String memberID) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("member.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (memberID.equals(list[0]) == true) {
                    setMemberID(list[0]);
                    super.setTelNo(list[1]);
                    super.setUsername(list[2]);
                    super.setPassword(list[3]);
                    super.setStatus(list[4]);
                    super.setDateCreated(list[5]);
                    super.setTimeCreated(list[6]);
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("-Account Details-");
        System.out.println("Member ID : " + getMemberID());
        System.out.println("Phone Number : " + super.getTelNo());
        System.out.println("Username : " + super.getUsername());
        System.out.println("Password : " + super.getPassword());
        System.out.println("Date Created : " + super.getDateCreated());
        System.out.println("Time Created : " + super.getTimeCreated());
    }

    public void editMember(String memberID, String field, String newInput) {
        try {
            File originalFile = new File("member.txt");
            File tempFile = new File("temp.txt");
            BufferedReader reader = new BufferedReader(new FileReader(originalFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(memberID) == true) {

                    if (field.equals("username") == true) {
                        list[2] = newInput;

                    } else if (field.equals("password") == true) {
                        list[3] = newInput;

                    } else if (field.equals("status") == true) {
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

    // Staff
    public void readMember() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("member.txt"));
            String line;
            System.out.printf("%-10s %-15s %-25s %-25s %-15s %-15s %-15s\n",
                    "MemberID", "Phone number", "Username", "Password", "Status", "Date Created", "Time Created");
            System.out.println("===========================================================================================================================");
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                memberID = list[0];
                super.setTelNo(list[1]);
                super.setUsername(list[2]);
                super.setPassword(list[3]);
                super.setStatus(list[4]);
                super.setDateCreated(list[5]);
                super.setTimeCreated(list[6]);

                System.out.printf("%-10s %-15s %-25s %-25s %-15s %-15s %-15s\n",
                        memberID, super.getTelNo(), super.getUsername(), super.getPassword(), super.getStatus(), super.getDateCreated(), super.getTimeCreated());
            }
            reader.close();
            System.out.println("===========================================================================================================================");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // validation
    public boolean usernameVal(String username) {
        return super.usernameVal(username, "member.txt", 2);
    }

    @Override
    public String generateID() {
        int id = 1001;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("member.txt"));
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

        return "M" + id;
    }

    @Override
    public String toString() {
        return memberID + "#" + super.toString();
    }

}
