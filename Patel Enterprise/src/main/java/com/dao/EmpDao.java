package com.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.bean.EmpBean;
import com.util.EmpUtil;

public class EmpDao {

	public static void insertEmp(EmpBean e)
	{
		try {
			Connection conn=EmpUtil.createConnecton();
			String sql="insert into empdata (fname,lname,email,mobile,address,password) values(?,?,?,?,?,?)";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1,e.getFname());
			pst.setString(2,e.getLname());
			pst.setString(3,e.getEmail());
			pst.setLong(4,e.getMobile());
			pst.setString(5,e.getAddress());
			pst.setString(6,e.getPassword());
			pst.executeUpdate();
		} catch (Exception e1) {e1.printStackTrace();}
	}
	
	public static EmpBean loginConnection(String email)
	{
		EmpBean e=null;
		try {
			Connection conn=EmpUtil.createConnecton();
			String sql="select * from empdata where email=? ";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1,email);
			ResultSet rs=pst.executeQuery();
			
			if(rs.next())
			{
				e=new EmpBean();
				e.setEid(rs.getInt("eid"));
				e.setEmail(rs.getString("email"));
				e.setPassword(rs.getString("password"));
				e.setFname(rs.getString("fname"));
				e.setLname(rs.getString("lname"));
				e.setAddress(rs.getString("address"));
				e.setMobile(rs.getLong("mobile"));
			}
		} catch (Exception e2) {	e2.printStackTrace();}
		return e;
	}
	
	public static void updateData(EmpBean e)
	{
		
		try {
			Connection conn=EmpUtil.createConnecton();
			String sql="update empdata set fname=?,lname=?,mobile=?,address=?,email=? where eid=? ";
			PreparedStatement pst=conn.prepareStatement(sql);
			  pst.setString(1, e.getFname());
		        pst.setString(2, e.getLname());
		        pst.setLong(3, e.getMobile());
		        pst.setString(4, e.getAddress());
		        pst.setString(5, e.getEmail());
		        pst.setInt(6, e.getEid());
		        pst.executeUpdate();
			
		} catch (Exception e2) {e2.printStackTrace();}
		
	}
}
