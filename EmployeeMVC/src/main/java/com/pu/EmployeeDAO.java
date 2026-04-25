package com.pu;

import java.sql.*;

public class EmployeeDAO {

    public int registerEmployee(Employee employee) throws Exception {

        String query = "INSERT INTO employee1 (id, first_name, last_name, username, password, address, contact) VALUES (?, ?, ?, ?, ?, ?, ?)";

        int result = 0;

        Class.forName("com.mysql.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee", "root", "root");

             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, employee.getId());
            ps.setString(2, employee.getFirstName());
            ps.setString(3, employee.getLastName());
            ps.setString(4, employee.getUsername());
            ps.setString(5, employee.getPassword());
            ps.setString(6, employee.getAddress());
            ps.setString(7, employee.getContact());

            result = ps.executeUpdate();
        }

        return result;
    }
}