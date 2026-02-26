<%@page import="com.bean.EmpBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Patel Enterprise | Login</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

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
    background:linear-gradient(135deg,#1e3c72,#2a5298,#667eea);
    background-size:300% 300%;
    animation:gradientMove 10s ease infinite;
}

@keyframes gradientMove{
    0%{background-position:0% 50%;}
    50%{background-position:100% 50%;}
    100%{background-position:0% 50%;}
}

.login-container{
    width:380px;
    padding:45px;
    border-radius:25px;
    background:rgba(255,255,255,0.15);
    backdrop-filter:blur(20px);
    box-shadow:0 25px 60px rgba(0,0,0,0.4);
    color:white;
    text-align:center;
    position:relative;
}

.login-container h1{
    font-size:26px;
    margin-bottom:5px;
    font-weight:700;
}

.login-container p{
    font-size:13px;
    margin-bottom:30px;
    opacity:0.8;
}

.input-group{
    margin-bottom:20px;
    text-align:left;
}

.input-group label{
    font-size:14px;
    font-weight:500;
    margin-bottom:6px;
    display:block;
}

.input-group input{
    width:100%;
    padding:12px 15px;
    border:none;
    border-radius:12px;
    font-size:14px;
    background:rgba(255,255,255,0.9);
    color:#333;
    transition:0.3s;
}

.input-group input:focus{
    outline:none;
    transform:scale(1.03);
    box-shadow:0 0 15px rgba(255,255,255,0.6);
}

.btn{
    width:100%;
    padding:14px;
    border:none;
    border-radius:15px;
    background:linear-gradient(135deg,#ff9966,#ff5e62);
    color:white;
    font-size:16px;
    font-weight:600;
    cursor:pointer;
    transition:0.3s;
    margin-top:10px;
}

.btn:hover{
    transform:translateY(-4px);
    box-shadow:0 15px 30px rgba(0,0,0,0.3);
}

.footer-text{
    margin-top:20px;
    font-size:13px;
}

.footer-text a{
    color:#fff;
    text-decoration:none;
    font-weight:600;
    border-bottom:1px solid white;
    transition:0.3s;
}

.footer-text a:hover{
    opacity:0.8;
}

@media(max-width:480px){
    .login-container{
        width:90%;
        padding:30px;
    }
}
.error-msg{
    background: rgba(255, 0, 0, 0.15);
    color: #ff4d4d;
    padding: 10px;
    border-radius: 10px;
    text-align: center;
    margin-bottom: 15px;
    font-size: 14px;
    font-weight: 500;
    border: 1px solid rgba(255, 77, 77, 0.5);
}
</style>
</head>
<body>

<div class="login-container">
    <h1> Patel Enterprise</h1>
    <p>Secure Login Portal</p>
 <% 
    String msg=(String)request.getAttribute("msg");
    %>
    <div class="error-msg" style="<%= (msg !=null ) ? "text-align : center;" : "display:none;"%>"><%= msg %></div>
    <form action="LogInController" method="post">
        <div class="input-group">
            <label> Username </label>
            <input type="text" name="email" placeholder="Enter username" >
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password" placeholder="Enter password" >
        </div>

        <button type="submit" class="btn" name="action" value="login">Log In</button>

        <div class="footer-text">
            Don't have an account? <a href="signup.jsp">Sign Up</a>
        </div>
    </form>
</div>

</body>
</html>