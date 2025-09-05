package com.example.jdbc;

import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    public void add(Employee e) {
        String sql = "INSERT INTO employees(id,name,department,salary) VALUES(?,?,?,?)";
        try (Connection c = DB.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());
            ps.executeUpdate();
        } catch (SQLException ex) { throw new RuntimeException(ex); }
    }
    public boolean update(Employee e) {
        String sql = "UPDATE employees SET name=?, department=?, salary=? WHERE id=?";
        try (Connection c = DB.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setDouble(3, e.getSalary());
            ps.setInt(4, e.getId());
            return ps.executeUpdate()>0;
        } catch (SQLException ex) { throw new RuntimeException(ex); }
    }
    public boolean delete(int id) {
        String sql = "DELETE FROM employees WHERE id=?";
        try (Connection c = DB.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate()>0;
        } catch (SQLException ex) { throw new RuntimeException(ex); }
    }
    public List<Employee> all() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT id,name,department,salary FROM employees";
        try (Connection c = DB.get(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Employee(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4)));
            return list;
        } catch (SQLException ex) { throw new RuntimeException(ex); }
    }
    public Employee find(int id) {
        String sql = "SELECT id,name,department,salary FROM employees WHERE id=?";
        try (Connection c = DB.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Employee(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
                return null;
            }
        } catch (SQLException ex) { throw new RuntimeException(ex); }
    }
}