/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.io.BufferedReader;
import java.io.File;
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
public class Account implements IdGenerator, DateTime {

    private String telNo;
    private String username;
    private String password;
    private String status;
    private String dateCreated;
    private String timeCreated;

    // Constructor
    public Account() {
        //
    }

    public Account(String telNo, String username, String password) {
        this.telNo = telNo;
        this.username = username;
        this.password = password;
        this.status = "Active";
        this.dateCreated = generateDate();
        this.timeCreated = generateTime();
    }

    // Getter and Setter
    public String getTelNo() {
        return telNo;
    }

    public void setTelNo(String telNo) {
        this.telNo = telNo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getTimeCreated() {
        return timeCreated;
    }

    public void setTimeCreated(String timeCreated) {
        this.timeCreated = timeCreated;
    }

    // Methods
    public static boolean usernameVal(String username, String filename, int index) {
        String[] arrUsername = username.split("");

        // validate length of username and '#' symbol
        if (username.length() >= 6 && username.length() <= 20) {
            for (String u : arrUsername) {
                if (u.equals("#") == true) {
                    System.out.println("\n*** Invalid symbol '#'. ***");
                    return false;
                }
            }
        } else {
            System.out.println("\n*** Length must between 6 to 20. ***");
            return false;
        }

        // check if username exists
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] accList = line.split("#");
                if (username.equals(accList[index])) {
                    System.out.println("\n*** Username " + username + " already exist! ***");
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

    public boolean passwordVal(String password) {
        String[] arrPassword = password.split("");

        if (password.length() >= 8 && password.length() <= 20) {
            for (String p : arrPassword) {
                if (p.equals("#") == true) {
                    System.out.println("\n*** Invalid symbol '#'. ***");
                    return false;
                }
            }
        } else {
            System.out.println("\n*** Length must between 8 to 20. ***");
            return false;
        }

        return true;
    }

    public boolean findID(Object o) {
        File filePath = new File("");
        String id = "";

        if (o instanceof Member) {
            filePath = new File("member.txt");
            id = ((Member) o).getMemberID();

        } else if (o instanceof Staff) {
            filePath = new File("staff.txt");
            id = ((Staff) o).getStaffID();
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] list = line.split("#");
                if (list[0].equals(id)) {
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

    @Override
    public String generateID() {
        return "";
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
        return telNo + "#" + username + "#" + password + "#" + status + "#" + dateCreated + "#" + timeCreated;
    }

}
