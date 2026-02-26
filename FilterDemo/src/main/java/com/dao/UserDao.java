package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bean.UserBean;
import com.util.UesrUtil;

public class UserDao {
	
	public static UserBean loginuser(String uname)
	{
		UserBean u=null;
		try {
			Connection conn= UesrUtil.creatConnection();
			String sql="select * from user where uname=?";
			PreparedStatement pst = conn.prepareStatement(sql);
			pst.setString(1,uname);
			ResultSet rs=pst.executeQuery();
			if(rs.next())
			{
				u=new UserBean(); 
				u.setUid(rs.getInt("uid"));
				u.setFname(rs.getString("fname"));
				u.setLname(rs.getString("lname"));
				u.setUname(rs.getString("uname"));
				u.setPassword(rs.getString("password"));
				
			}
		} catch (Exception e) {e.printStackTrace();}
		return u;
	}
}
