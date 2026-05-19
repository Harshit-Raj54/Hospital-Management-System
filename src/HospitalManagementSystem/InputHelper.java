package HospitalManagementSystem;

import java.util.Scanner;

public class InputHelper {

    public static int getIntInput(Scanner sc, String message){
        while(true){
            System.out.print(message);
            if(sc.hasNextInt()){
                int value = sc.nextInt();
                sc.nextLine(); // clear buffer

                if(value == 0){
                    System.out.println("Returning to menu...");
                    return 0;
                }

                if(value > 0 && value <= 120){
                    return value;
                } else {
                    System.out.println("Invalid age! Enter between 1–120.");
                }

            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }
    }

    public static String getNameInput(Scanner sc, String message){
        while(true){
            System.out.print(message);
            String input = sc.nextLine();
            if(input.equals("0")){
                System.out.println("Returning to menu...");
                return "0";
            }

            if(input.matches("[a-zA-Z ]+")){
                return input;
            } else {
                System.out.println("Invalid name! Only letters allowed.");
            }
        }
    }

    public static String getGenderInput(Scanner sc, String message){
        while(true){
            System.out.print(message);
            String input = sc.nextLine();
            if(input.equals("0")){
                System.out.println("Returning to menu...");
                return "0";
            }

            if(input.equalsIgnoreCase("Male") || input.equalsIgnoreCase("Female")){
                return input;
            } else {
                System.out.println("Invalid gender! Enter Male or Female.");
            }
        }
    }

    public static String getDateInput(Scanner sc, String message){
        while(true){
            System.out.print(message);
            String input = sc.nextLine();

            if(input.matches("\\d{4}-\\d{2}-\\d{2}")){
                return input;
            } else {
                System.out.println("Invalid date format! Use YYYY-MM-DD.");
            }
        }
    }
}