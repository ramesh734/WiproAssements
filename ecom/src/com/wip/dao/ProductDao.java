package com.wip.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.wip.util.MyDBConnection;
import com.wipro.java8.Product;

public class ProductDao {

	Connection con;
	Statement stmt;
	PreparedStatement ps;
	ResultSet rs;
	CallableStatement cs;

	public void insertProduct(Product pr) {
		try {
			con = MyDBConnection.getMyDBConnection();
			ps = con.prepareStatement("insert into product values(?,?)");
			ps.setInt(1, pr.getPid());
			ps.setString(2, pr.getPname());
			int noofrows = ps.executeUpdate();
			System.out.println(noofrows + " inserted successfully !!!!");

		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

	public void retrieveProducts() {
		try {
			con = MyDBConnection.getMyDBConnection();
			stmt = con.createStatement();
			rs = stmt.executeQuery("select * from product");
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " -- " + rs.getString(2));

			}
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}
		public void updateProduct(Product pr) {
			try {
				con = MyDBConnection.getMyDBConnection();
				
				ps = con.prepareStatement("update Product set pname=? where pid=?");
				
				ps.setString(1, pr.getPname());
				ps.setInt(2, pr.getPid());
				int noofrows = ps.executeUpdate();
				System.out.println(noofrows + " Updated successfully !!!!");
				
				
			} catch (SQLException e) {

				e.printStackTrace();
			}

		
//update Product set pname=? where pid=?
	}

	public void deleteProduct(Product pr) {
			try {
				con = MyDBConnection.getMyDBConnection();
				
				ps = con.prepareStatement("delete from Product where pid=?");
				ps.setInt(1, pr.getPid());
				//ps.setString(2, pr.getPname());
				int noofrows = ps.executeUpdate();
				System.out.println(noofrows + " deleted successfully !!!!");
				
				
			} catch (SQLException e) {

				e.printStackTrace();
			}
//delete from product where pid=?;
	}
public void insertProductUsingProcedure(Product pr) {
		
		try {
			con = MyDBConnection.getMyDBConnection();
			cs=con.prepareCall("{call createProduct(?,?)} ");
			cs.setInt(1, pr.getPid());
			cs.setString(2, pr.getPname());
			int rowsupdated = cs.executeUpdate();
			System.out.println(rowsupdated + "inserted via procedure..");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
public void productNameUsingId(Product pr) {
	try {
		con = MyDBConnection.getMyDBConnection();
		cs=con.prepareCall("{call productUsingId(?)} ");
		cs.setInt(1,pr.getPid());
		rs=cs.executeQuery();
		if(rs.next()) {
		System.out.println("Product Name:"+rs.getString("pname"));
		}else {
			System.out.println("NOT FOUND");
		}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	
}
}
