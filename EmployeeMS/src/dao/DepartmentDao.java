package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;

public class DepartmentDao {
	public void getAllDept() {
		
		String query="SELECT *FROM department";
		try(Connection conn = DBConnection.getConnection();
	        PreparedStatement ps = conn.prepareStatement(query)) {
			
			System.out.println("Department Records:");
        	ResultSet rs=ps.executeQuery(query);
        	System.out.println("Dept Id|Dept Names");
        	while(rs.next()) {
        		System.out.println(rs.getInt("d_id")+"    |  "+rs.getString("d_name"));
        	}
		}catch(Exception e) {
			
		}
	}
}
