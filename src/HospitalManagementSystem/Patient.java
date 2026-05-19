package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Patient {
    private Connection connection;
    private Scanner sc;

    public Patient(Connection connection,Scanner sc){
        this.connection = connection;
        this.sc = sc;
    }
    public void addPatient(){
        System.out.println("Enter 0 anytime to go back to menu");
        sc.nextLine();
        String name = InputHelper.getNameInput(sc, "Enter Patient Name: ");
        if(name.equals("0")){
            return;
        }

        int age = InputHelper.getIntInput(sc, "Enter Patient Age: ");
        if(age == 0){
            return;
        }
        String gender = InputHelper.getGenderInput(sc, "Enter Patient Gender (Male/Female): ");
        if(gender.equals("0")){
            return;
        }

        try{
            String query = "INSERT INTO patients(name,age,gender) VALUES(?,?,?)";
            PreparedStatement prepareStatement = connection.prepareStatement(query);
            prepareStatement.setString(1,name);
            prepareStatement.setInt(2, age);
            prepareStatement.setString(3, gender);
            int affectedRows = prepareStatement.executeUpdate();
            if(affectedRows>0){
                System.out.println("Patient Added Successfully!!");
            } else {
                System.out.println("Failed to add Patient!!");
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void viewPatients(){
        String query = "select * from patients";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Patients: ");
            System.out.println("+------------+--------------------+----------+------------+");
            System.out.println("| Patient Id | Name               | Age      | Gender     |");
            System.out.println("+------------+--------------------+----------+------------+");
            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getNString("gender");
                System.out.printf("| %-10d | %-18s | %-8d | %-10s |\n",id,name,age,gender);
                System.out.println("+------------+--------------------+----------+------------+");
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void removePatient(){
        int id = InputHelper.getIntInput(sc, "Enter Patient ID to remove: ");
        if(!getPatientById(id)){
            System.out.println("Patient not found!");
            return;
        }
        String query = "DELETE FROM patients WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            int AffctedRows = preparedStatement.executeUpdate();
            if(AffctedRows>0){
                System.out.println("Patient Removed Successfully");
            } else {
                System.out.println("Failed to Remove Patient");
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
    }
    public boolean getPatientById(int id){
        String query = "SELECT * FROM patients WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            } else {
                return false;
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
