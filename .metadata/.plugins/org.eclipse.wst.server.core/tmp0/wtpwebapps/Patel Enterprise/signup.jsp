<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patel Enterprise | Sign Up</title>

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
    background: linear-gradient(135deg, #1e3c72, #2a5298, #6a11cb);
    background-size: 300% 300%;
    animation: gradientMove 8s ease infinite;
}

@keyframes gradientMove {
    0%{background-position:0% 50%;}
    50%{background-position:100% 50%;}
    100%{background-position:0% 50%;}
}

.container{
    width:420px;
    padding:40px;
    border-radius:25px;
    background:rgba(255,255,255,0.12);
    backdrop-filter: blur(20px);
    box-shadow:0 20px 40px rgba(0,0,0,0.3);
    color:white;
}

.container h2{
    text-align:center;
    margin-bottom:25px;
    font-weight:600;
    letter-spacing:1px;
}

.input-group{
    margin-bottom:15px;
}

.input-group label{
    font-size:14px;
    display:block;
    margin-bottom:5px;
}

.input-group input,
.input-group textarea{
    width:100%;
    padding:12px;
    border:none;
    border-radius:12px;
    outline:none;
    font-size:14px;
}

.input-group input:focus,
.input-group textarea:focus{
    box-shadow:0 0 10px rgba(255,255,255,0.7);
}

textarea{
    resize:none;
}

.btn{
    width:100%;
    padding:12px;
    margin-top:10px;
    border:none;
    border-radius:12px;
    background:white;
    color:#2a5298;
    font-size:16px;
    font-weight:600;
    cursor:pointer;
    transition:0.3s;
}

.btn:hover{
    transform:translateY(-3px);
    background:#f1f1f1;
}

.footer-text{
    text-align:center;
    margin-top:15px;
    font-size:14px;
}

.footer-text a{
    color:#fff;
    font-weight:500;
    text-decoration:none;
}
.btn{
    width:100%;
    padding:14px;
    margin-top:12px;
    border:none;
    border-radius:14px;
    background: linear-gradient(135deg, #ff6a00, #ee0979);
    color:white;
    font-size:16px;
    font-weight:600;
    cursor:pointer;
    transition:0.4s ease;
    letter-spacing:1px;
}

.btn:hover{
    transform: translateY(-3px);
    box-shadow: 0 10px 25px rgba(238, 9, 121, 0.5);
    background: linear-gradient(135deg, #ee0979, #ff6a00);
}
.footer-text a:hover{
    text-decoration:underline;
}

@media(max-width:480px){
    .container{
        width:90%;
        padding:25px;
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

.success-msg{
    background: rgba(0, 255, 127, 0.15);
    color: #00ff99;
    padding: 10px;
    border-radius: 10px;
    text-align: center;
    margin-bottom: 15px;
    font-size: 14px;
    font-weight: 500;
    border: 1px solid rgba(0, 255, 153, 0.5);
}
.modal {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: rgba(0,0,0,0.6);
    display: none;
    justify-content: center;
    align-items: center;
}

.modal-content {
    background: white;
    padding: 25px;
    border-radius: 15px;
    text-align: center;
    width: 300px;
    animation: pop 0.3s ease;
}

@keyframes pop {
    from {transform: scale(0.7); opacity: 0;}
    to {transform: scale(1); opacity: 1;}
}

.modal-content h3 {
    margin-bottom: 15px;
    color: #333;
}
.close-btn {
    margin-top: 15px;
    padding: 8px 20px;
    border: none;
    border-radius: 20px;
    background: #ff512f;
    color: white;
    cursor: pointer;
}
</style>
</head>

<body>

<div class="container">
    <h2>Patel Enterprise</h2>
    <% 
    String err=(String)request.getAttribute("err");
    %>
    <div class="error-msg" style="<%= (err !=null ) ? "text-align : center;" : "display:none;"%>"><%= err %></div>
    <form action="SignUpController" method="post" >

        <div class="input-group">
            <label>First Name</label>
            <input type="text" name="fname" value="<%= request.getAttribute("fname") != null ? request.getAttribute("fname") : ""  %>">
        </div>

        <div class="input-group">
            <label>Last Name</label>
            <input type="text" name="lname" value="<%= request.getAttribute("lname") != null ? request.getAttribute("lname") : ""  %>">
        </div>
        
        <div class="input-group">
            <label>Email</label>
            <input name="email" value="<%= request.getAttribute("email") != null ? request.getAttribute("email") : ""  %>">
        </div>

        <div class="input-group">
            <label>Mobile</label>
            <input type="tel" name="mobile" value="<%= request.getAttribute("mobile") != null ? request.getAttribute("mobile") : ""  %>" >
        </div>

        <div class="input-group">
            <label>Address</label>
            <textarea rows="2" name="address" ><%= request.getAttribute("address") != null ? request.getAttribute("address") : ""  %></textarea>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password"  >
        </div>

        <div class="input-group">
            <label>Confirm Password</label>
            <input type="password" name="confirmpassword" >
        </div>

        <button type="submit" class="btn" name="action" value="signup">Sign Up</button>

        <div class="footer-text">
            Already have an account? 
            <a href="login.jsp">Sign In</a>
        </div>

    </form>
</div>
<%
String sucess = (String) request.getAttribute("sucess");
%>

<div class="modal" id="popup"
     style="<%= (sucess != null) ? "display:flex;" : "display:none;" %>">

    <div class="modal-content">
        <h3>
            <%= sucess %>
        </h3>

        <!-- Close button just reloads page -->
        <a href="login.jsp">
            <button class="close-btn">OK</button>
        </a>
    </div>
</div>
</body>
</html>