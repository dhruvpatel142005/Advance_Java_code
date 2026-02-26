<%@page import="com.bean.EmpBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Patel Enterprise | Profile</title>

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
    background: linear-gradient(135deg, #141e30, #243b55);
}

.card{
    width:520px;
    padding:45px;
    border-radius:25px;
    background:rgba(255,255,255,0.08);
    backdrop-filter: blur(18px);
    box-shadow:0 25px 50px rgba(0,0,0,0.5);
    color:white;
}

.card h2{
    text-align:center;
    margin-bottom:30px;
    font-weight:600;
    letter-spacing:1px;
}

/* FORM FIELDS */
.profile-field{
    margin-bottom:18px;
}

.profile-field label{
    font-size:14px;
    display:block;
    margin-bottom:6px;
    opacity:0.9;
}

.profile-field input,
.profile-field textarea{
    width:100%;
    padding:12px;
    border:none;
    border-radius:12px;
    outline:none;
    font-size:14px;
    background:rgba(255,255,255,0.15);
    color:white;
}

.profile-field input::placeholder,
.profile-field textarea::placeholder{
    color:rgba(255,255,255,0.6);
}

.profile-field input:focus,
.profile-field textarea:focus{
    box-shadow:0 0 12px rgba(0,255,255,0.7);
}

/* BUTTONS */
.btn-group{
    display:flex;
    justify-content:space-between;
    margin-top:30px;
}

.btn{
    padding:12px 28px;
    border:none;
    border-radius:14px;
    font-weight:600;
    font-size:14px;
    cursor:pointer;
    transition:0.3s ease;
    text-decoration:none;
    color:white;
}

/* Home Button */
.home-btn{
    background: linear-gradient(135deg, #00c6ff, #0072ff);
}

.home-btn:hover{
    transform:translateY(-3px);
    box-shadow:0 10px 25px rgba(0,114,255,0.5);
}

/* Update Button */
.update-btn{
    background: linear-gradient(135deg, #ff9966, #ff5e62);
}

.update-btn:hover{
    transform:translateY(-3px);
    box-shadow:0 10px 25px rgba(255,94,98,0.5);
}

@media(max-width:550px){
    .card{
        width:90%;
        padding:30px;
    }
}
</style>
</head>

<body>
<%
EmpBean e=(EmpBean)session.getAttribute("e");
%>
<div class="card">
    <h2>Patel Enterprise Profile</h2>

    <!-- FORM START -->
    <form action="ProfileController" method="post">

        <div class="profile-field">
            <label>First Name</label>
            <input type="text" name="fname" value="<%=e.getFname() %>">
        </div>

        <div class="profile-field">
            <label>Last Name</label>
            <input type="text" name="lname" value="<%=e.getLname() %>">
        </div>

        <div class="profile-field">
            <label>Email</label>
            <input type="email" name="email" value="<%= e.getEmail()%>">
        </div>

        <div class="profile-field">
            <label>Mobile</label>
            <input type="tel" name="mobile" value="<%=e.getMobile() %>">
        </div>

        <div class="profile-field">
            <label>Address</label>
            <textarea rows="2" name="address" ><%= e.getAddress()%></textarea>
        </div>

        <div class="btn-group">
            <a href="home.jsp" class="btn home-btn">Home</a>
            <input type="hidden" name="eid" value="<%= e.getEid() %>">
            <button type="submit" class="btn update-btn" name="action" value="update">Update</button>
        </div>

    </form>
    <!-- FORM END -->

</div>

</body>
</html>