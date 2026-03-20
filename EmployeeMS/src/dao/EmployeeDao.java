package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import model.Employee;
import util.DBConnection;

public class EmployeeDao {
	Scanner sc=new Scanner(System.in);
	Employee emp=new Employee();
	
   public void insertEmp() {
	   String query = "INSERT INTO employee VALUES (?, ?, ?, ?, ?)";

       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

    	 
    	  System.out.println("Enter your ID:");
    	  int id=sc.nextInt();
    	  emp.setId(id);
    	  
    	  System.out.println("Enter your Name:");
    	  String name=sc.next();
    	  emp.setName(name);
    	  
    	  System.out.println("Enter your phone number:");
    	  long phone=sc.nextLong();
    	  emp.setPhone(phone);
    	  
    	  System.out.println("Enter your salary:");
    	  long salary=sc.nextLong();
    	  emp.setSalary(salary);
    	  
    	  System.out.println("Enter your Department Id:");
    	  int d_id=sc.nextInt();
    	  emp.setDeptId(d_id);
    	  
    	   ps.setInt(1, emp.getId());
           ps.setString(2, emp.getName());
           ps.setLong(3, emp.getPhone());
           ps.setLong(4, emp.getSalary());
           ps.setInt(5, emp.getDeptId());

           int rows = ps.executeUpdate();
           System.out.println("Employee added...");

       } catch (SQLException e) {
           e.printStackTrace();
       }

	}
	
    public void getAllEmps() {
    	String query = "SELECT * FROM employee";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {
        	
        	System.out.println("Employee Records:");
        	ResultSet rs=ps.executeQuery(query);
        	System.out.println("Id |Names    |Phone        |Salary   |Department Id");
        	while(rs.next()) {
        		System.out.println(rs.getInt("id")+"  |  "+rs.getString("name")+"  |  "+rs.getInt("phone")+"  |  "+rs.getLong("salary")+"  |  "+rs.getInt("d_id"));
        	}
        	
        }catch(SQLException e) {
        	e.printStackTrace();
        }
		
	}
    
    public void updateEmp(int ch) {
    	if(ch==1) {
    		String query1 = "SELECT * FROM employee WHERE id=?";
    		String query2 = "UPDATE employee SET salary=? WHERE id=?";

    		try (Connection conn = DBConnection.getConnection()) {

    		    System.out.println("Enter your Id:");
    		    int id = sc.nextInt();

    		    PreparedStatement ps1 = conn.prepareStatement(query1);
    		    ps1.setInt(1, id);

    		    ResultSet rs = ps1.executeQuery();

    		    if(rs.next()) {

    		        System.out.println("Enter updated salary:");
    		        long salary = sc.nextLong();

    		        PreparedStatement ps2 = conn.prepareStatement(query2);

    		        ps2.setLong(1, salary);
    		        ps2.setInt(2, id);

    		        ps2.executeUpdate();

    		        System.out.println("Salary Updated Successfully");

    		        ps2.close();
    		        } else {

    		        System.out.println("Employee Not Found");

    		    }
              ps1.close();
    		} catch(SQLException e) {
    		    e.printStackTrace();
    		}
    	}else if(ch==2) {
    		String query1 = "SELECT * FROM employee WHERE id=?";
    		String query2 = "UPDATE employee SET phone=? WHERE id=?";

    		try (Connection conn = DBConnection.getConnection()) {

    		    System.out.println("Enter your Id:");
    		    int id = sc.nextInt();

    		    PreparedStatement ps1 = conn.prepareStatement(query1);
    		    ps1.setInt(1, id);

    		    ResultSet rs = ps1.executeQuery();

    		    if(rs.next()) {

    		        System.out.println("Enter updated phone no.:");
    		        long phone=sc.nextLong();

    		        PreparedStatement ps2 = conn.prepareStatement(query2);

    		        ps2.setLong(1, phone);
    		        ps2.setInt(2, id);

    		        ps2.executeUpdate();

    		        System.out.println("Phone no. Updated Successfully");
                    ps2.close();
    		    } else {

    		        System.out.println("Employee Not Found");

    		    }
              ps1.close();
    		} catch(SQLException e) {
    		    e.printStackTrace();
    		}
    	}else {
    		String query1 = "SELECT * FROM employee WHERE id=?";
    		String query2 = "UPDATE employee SET d_id=? WHERE id=?";

    		try (Connection conn = DBConnection.getConnection()) {

    		    System.out.println("Enter your Id:");
    		    int id = sc.nextInt();

    		    PreparedStatement ps1 = conn.prepareStatement(query1);
    		    ps1.setInt(1, id);

    		    ResultSet rs = ps1.executeQuery();

    		    if(rs.next()) {

    		        System.out.println("Enter updated department id:");
    		        int d_id = sc.nextInt();

    		        PreparedStatement ps2 = conn.prepareStatement(query2);

    		        ps2.setInt(1, d_id);
    		        ps2.setInt(2, id);

    		        ps2.executeUpdate();

    		        System.out.println("Department Updated Successfully");
                    ps2.close();
    		    } else {

    		        System.out.println("Employee Not Found");

    		    }
              ps1.close();
    		} catch(SQLException e) {
    		    e.printStackTrace();
    		}
    	}
    }
    
    public void deleteEmp() {	
		String query1 = "DELETE FROM employee WHERE id=?";
     	 
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query1)) {
       	 
       	 System.out.println("Enter your Id:");
       	 int id=sc.nextInt();
       	 ps.setInt(1, id);	 
       	 ps.executeUpdate();
         System.out.println("Employee with id:"+id+" is deleted...");
        }catch(SQLException e) {e.printStackTrace();}
		
    }
}
