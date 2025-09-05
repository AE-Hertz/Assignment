package com.example.jdbc;

import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Connection c = DB.get()) {
            c.createStatement().executeUpdate("CREATE TABLE IF NOT EXISTS employees(id INT PRIMARY KEY, name VARCHAR(100), department VARCHAR(100), salary DOUBLE)");
        }
        EmployeeDAO dao = new EmployeeDAO();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add");
            System.out.println("2 Update");
            System.out.println("3 Delete");
            System.out.println("4 Display");
            System.out.println("5 Find");
            System.out.println("6 Exit");
            String choice = sc.nextLine().trim();
            if (choice.equals("1")) {
                try {
                    System.out.println("Id");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Name");
                    String name = sc.nextLine();
                    System.out.println("Department");
                    String dept = sc.nextLine();
                    System.out.println("Salary");
                    double sal = Double.parseDouble(sc.nextLine());
                    dao.add(new Employee(id,name,dept,sal));
                } catch (Exception e) { System.out.println("Invalid"); }
            } else if (choice.equals("2")) {
                try {
                    System.out.println("Id");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.println("Name");
                    String name = sc.nextLine();
                    System.out.println("Department");
                    String dept = sc.nextLine();
                    System.out.println("Salary");
                    double sal = Double.parseDouble(sc.nextLine());
                    boolean ok = dao.update(new Employee(id,name,dept,sal));
                    if (!ok) System.out.println("Not found");
                } catch (Exception e) { System.out.println("Invalid"); }
            } else if (choice.equals("3")) {
                try {
                    System.out.println("Id");
                    int id = Integer.parseInt(sc.nextLine());
                    boolean ok = dao.delete(id);
                    if (!ok) System.out.println("Not found");
                } catch (Exception e) { System.out.println("Invalid"); }
            } else if (choice.equals("4")) {
                for (Employee e : dao.all()) System.out.println(e.getId()+" "+e.getName()+" "+e.getDepartment()+" "+e.getSalary());
            } else if (choice.equals("5")) {
                try {
                    System.out.println("Id");
                    int id = Integer.parseInt(sc.nextLine());
                    Employee e = dao.find(id);
                    if (e==null) System.out.println("Not found");
                    else System.out.println(e.getId()+" "+e.getName()+" "+e.getDepartment()+" "+e.getSalary());
                } catch (Exception e) { System.out.println("Invalid"); }
            } else if (choice.equals("6")) break;
            else System.out.println("Invalid");
        }
        sc.close();
    }
}