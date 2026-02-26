package com.dao;

import java.awt.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.bean.StudentBean1;
import com.util.StudentUtil1;

public class StudentDao1 {

	public static void insertstudent(StudentBean1 s)
	{
		try {
			Connection conn=StudentUtil1.getconnection();
			String sql="insert into student1(fname,lname,email,mobile,address,password) values(?,?,?,?,?,?)";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1,s.getFname());
			pst.setString(2,s.getLname());
			pst.setString(3,s.getEmail());
			pst.setLong(4,s.getMobile());
			pst.setString(5,s.getAddress());
			pst.setString(6,s.getPassword());
			pst.executeUpdate();
			
			
		} catch (Exception e) {e.printStackTrace();
			
		}
	}
	
	public static java.util.List<StudentBean1> getallStudents()
	{
		java.util.List<StudentBean1> list = new ArrayList<>();
		try {
			Connection conn=StudentUtil1.getconnection();
			String sql ="Select * from student1";
			PreparedStatement pst=conn.prepareStatement(sql);
			ResultSet rs=pst.executeQuery();
			
			while(rs.next())
			{
				StudentBean1 s=new StudentBean1();
				s.setSid(rs.getInt("sid"));
				s.setFname(rs.getString("fname"));
				s.setLname(rs.getString("lname"));
				s.setEmail(rs.getString("email"));
				s.setMobile(rs.getLong("mobile"));
				s.setAddress(rs.getString("address"));
				s.setPassword(rs.getString("password"));
				list.add(s);
				
			}
		} catch (Exception e) {
			
		}
		return list;
	}
	
	public static void deleteStudent(int sid)
	{
		try {
			Connection conn=StudentUtil1.getconnection();
			String sql ="delete from student1 where sid=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setInt(1, sid);
			pst.executeUpdate();
		} catch (Exception e) {e.printStackTrace();
		}
	}
}
