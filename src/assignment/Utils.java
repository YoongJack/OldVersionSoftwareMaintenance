/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author Yong
 */
public class Utils {

    Scanner scanner = new Scanner(System.in);

    public Utils() {
        //
    }

    public void store(String fileName, Object o) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true));
            writer.write(o.toString());
            writer.newLine();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void pressEnter() {
        System.out.println("Press 'Enter' to continue...");
        scanner.nextLine();
    }
    
    public String nonEmptyInput() {
        String userInput = "";
        
        userInput = scanner.nextLine().trim();
        
        while (userInput.isEmpty()){
            System.out.println("*** Please enter something ***\n");
            System.out.print("Choice > ");
            userInput = scanner.nextLine().trim();
        }
        return userInput;
    }

//    public boolean intVal(int input) {
//        Scanner scanner = new Scanner(System.in);F
//        try {
//            input = scanner.nextInt();
//            return true; // If no exception is thrown, input is valid
//        } catch (InputMismatchException e) {
//            // Clear the scanner buffer and inform the user of the error
//            scanner.nextLine(); // Clear the invalid input
//            System.out.println("Invalid input. Please enter an integer.");
//        }
//        return false;
//    }
//    if (utils.backVal(telNo) == true){
//        back = true;
//        break;
//    }
}
