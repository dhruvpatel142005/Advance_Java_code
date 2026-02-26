
<%@page import="com.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<%
UserBean u=null;
if(session!=null)
{
	if(session.getAttribute("u")!=null)
	{
		u=(UserBean)session.getAttribute("u");
	}
}
%>
</head>
<body>
<% if(u!=null)
{
%>
<h1>Welcome <%=u.getFname() %> <%=u.getLname() %> </h1>
<%
}
else
{
%>
<h1>Welcome guest</h1>
<%} %>
</body>
</html>