package main.session7;

import main.database.Database;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Demo1 {
    public static void main(String[] args){

        try {
            StudentDaoImpl sd = new StudentImpl();
            ArrayList<Student> arr = sd.getAll();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}