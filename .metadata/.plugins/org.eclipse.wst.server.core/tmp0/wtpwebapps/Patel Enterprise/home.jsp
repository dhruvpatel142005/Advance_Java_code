<%@page import="com.bean.EmpBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<script src="https://cdn.tailwindcss.com"></script>
<meta charset="UTF-8">
<title>Patel Enterprise | Home</title>

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Poppins',sans-serif;
}

body{
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
    background-size: 300% 300%;
    animation: gradientMove 8s ease infinite;
}

@keyframes gradientMove {
    0%{background-position:0% 50%;}
    50%{background-position:100% 50%;}
    100%{background-position:0% 50%;}
}

.main-container{
    width:500px;
    padding:50px;
    border-radius:25px;
    background:rgba(255,255,255,0.12);
    backdrop-filter: blur(20px);
    box-shadow:0 20px 40px rgba(0,0,0,0.4);
    color:white;
    text-align:center;
}

.main-container h1{
    font-size:32px;
    margin-bottom:15px;
    font-weight:600;
}

.main-container p{
    font-size:16px;
    margin-bottom:30px;
    opacity:0.9;
}

.btn-group{
    display:flex;
    justify-content:center;
    gap:15px;
}

.btn{
    padding:12px 25px;
    border:none;
    border-radius:12px;
    background: linear-gradient(135deg, #ff512f, #dd2476);
    color:white;
    font-size:15px;
    font-weight:600;
    cursor:pointer;
    transition:0.3s;
    text-decoration:none;
}

.btn:hover{
    transform:translateY(-3px);
    box-shadow:0 10px 25px rgba(221, 36, 118, 0.5);
}

.logout{
    background: linear-gradient(135deg, #2193b0, #6dd5ed);
}

.logout:hover{
    box-shadow:0 10px 25px rgba(33, 147, 176, 0.5);
}

@media(max-width:500px){
    .container{
        width:90%;
        padding:30px;
    }
}
</style>
</head>

<body>
<%
EmpBean e=null;
if(session!=null)
{
	if(session.getAttribute("e")!=null)
	{
		e =(EmpBean)session.getAttribute("e");
	}
		
	if(e == null){
	    response.sendRedirect("login.jsp");
	    return;
	}
}
%>

<%
String msg = (String) session.getAttribute("msg");
if(msg != null){
%>

<div id="alertBox" 
     class="fixed top-5 left-1/2 transform -translate-x-1/2 
            bg-green-500 text-white px-6 py-3 
            rounded-lg shadow-lg 
            transition-all duration-300 ease-in-out 
            opacity-0 translate-y-[-20px]">

    <%= msg %>
</div>

<script>
    const alertBox = document.getElementById("alertBox");

    // Show animation
    setTimeout(() => {
        alertBox.classList.remove("opacity-0", "translate-y-[-20px]");
        alertBox.classList.add("opacity-100", "translate-y-0");
    }, 100);

    // Hide after 5 seconds
    setTimeout(() => {
        alertBox.classList.remove("opacity-100");
        alertBox.classList.add("opacity-0");
    }, 3000);
</script>

<%
    session.removeAttribute("msg");
}
%>
<div class="main-container">
<h1>Welcome <%=e.getFname() %> <%= e.getLname()  %></h1>
    <h3>Welcome to Patel Enterprise 🎉</h3>        
    <p>Your account has been successfully logged in.</p>

    <div class="btn-group">
    
        <a href="profile.jsp" class="btn" name="action" value="profile">Profile</a>
        <a href="LogoutController" class="btn logout">Logout</a>
    </div>
</div>

</body>
</html>