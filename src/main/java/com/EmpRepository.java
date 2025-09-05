package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EmpRepository {

    
    //Method to add a new employee
    

    public void addEmp(String ename, double esalary, String hire_date, String eaddress) {

        String insertSql = "INSERT into emp1288565 (ename,esalary,hire_date,eaddress) VALUES (? , ? , ? , ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pdst = conn.prepareStatement(insertSql);

            pdst.setString(1, ename);
            pdst.setDouble(2, esalary);
          pdst.setDate(3, java.sql.Date.valueOf(hire_date));

            pdst.setString(4, eaddress);

            int rowsInserted = pdst.executeUpdate();

            if(rowsInserted > 0) {
                System.out.println("Employee added successfully");
            }

        } catch (SQLException e) {
            System.out.println("Failed to add employee");
            e.printStackTrace();
        }

    }

    //Method to update an employee's details

    public void updateEmp(int eid ,String ename, double esalary, String hire_date, String eaddress ){

            String updateSql = "Update emp1288565 set ename = ? , esalary = ? , hire_date = ? ,eaddress = ? where eid = ? ";


            try {
                Connection conn = DBConnection.getConnection();
                PreparedStatement pdst2 = conn.prepareStatement(updateSql);
                pdst2.setString(1, ename);
                pdst2.setDouble(2, esalary);
                pdst2.setDate(3, java.sql.Date.valueOf(hire_date));
                pdst2.setString(4, eaddress);
                pdst2.setInt(5, eid);

                int rowsUpdated = pdst2.executeUpdate();
                System.out.println(rowsUpdated > 0 ? "Employee updated successfully" : "No employee found in the given id " + eid);
                
            } catch (SQLException e) {

                System.out.println("Failed to update employee");
                e.printStackTrace();
            }
    }

    //Method to delete an employee by id 

    public void deleteEmp (int eid){
        String delEmp = "Delete from emp1288565 where eid = ?";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement pdst3 = conn.prepareStatement(delEmp);
            pdst3.setInt(1, eid);
            int rowsDeleted = pdst3.executeUpdate();
            if (rowsDeleted>0){
                System.out.println("Employee deleted successfully");
            }else {
                System.out.println("No employee found in the eid " + eid);
            }
        } catch (SQLException e) {
            System.out.println("Failed to delete employee");
        }
    }

    // Display all Emp
    public void getAllEmp() {
        String selectSQL = "SELECT * FROM emp1288565";

        try (Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement(); 
        ResultSet rs = stmt.executeQuery(selectSQL)) {

            System.out.println("📋 Employee List:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("eid")
                        + ", Name: " + rs.getString("ename")
                        + ", Salary: " + rs.getDouble("esalary")
                        + ", Hire Date : " + rs.getDate("hire_date")
                        + ", Address: " + rs.getString("eaddress"));
            }

        } catch (SQLException e) {
            System.err.println("❌ Failed to fetch Employee.");
            e.printStackTrace();
        }
    }

}
