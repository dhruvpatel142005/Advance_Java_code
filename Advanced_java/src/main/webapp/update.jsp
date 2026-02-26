<%@page import="com.bean.StudentBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Page</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            height: 100vh;
            background: linear-gradient(135deg, #4e73df, #1cc88a);
            display: flex;
            justify-content: center;X
            align-items: center;
        }

        .container {
            background: #fff;
            padding: 30px;
            width: 400px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
        }

        .container h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }

        .input-group {
            margin-bottom: 15px;
        }

        .input-group label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #555;
        }

        .input-group input,
        .input-group textarea {
            width: 100%;
            padding: 10px;
            border-radius: 6px;
            border: 1px solid #ccc;
            outline: none;
            transition: 0.3s;
        }

        .input-group input:focus,
        .input-group textarea:focus {
          border-color: #4e73df;
        }

        textarea {
            resize: none;
            height: 70px;
        }

        .btn {
            width: 100%;
            padding: 12px;
            background: #4e73df;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
            transition: 0.3s;
        }

        .btn:hover {
            background: #2e59d9;
        }

        .login-link {
            text-align: center;
            margin-top: 10px;
        }

        .login-link a {
            text-decoration: none;
            color: #4e73df;
            font-weight: bold;
        }

        .login-link a:hover {
            text-decoration: underline;
        }

        @media(max-width: 450px) {
            .container {
                width: 90%;
            }
        }

    </style>
</head>
<body>

<div class="container">
    <h2>Create Account</h2>
	  <%
    	StudentBean s=(StudentBean)request.getAttribute("s");
    %>
    <form method="post" action="StudentController">
  
    <input type="hidden" name="sid" value= "<%= s.getSid() %>">
        <div class="input-group">
            <label>First Name</label>
            <input type="text" name="fname" value="<%=s.getfname() %>">
        </div>

        <div class="input-group">
            <label>Last Name</label>
            <input type="text" name="lname" value="<%=s.getlname() %>">
        </div>

        <div class="input-group">
            <label>Email</label>
            <input type="email" name="email" value="<%=s.getEmail() %>">
        </div>

        <div class="input-group">
            <label>Mobile Number</label>
            <input type="tel" name="mobile" value="<%=s.getMobile() %>">
        </div>

        <div class="input-group">
            <label>Address</label>
            <textarea name="address" ><%=s.getAddress()%></textarea>
        </div>
	 <button type="submit" name="action" value="update" class="btn">Update</button>

    </form>
</div>

</body>
</html>
