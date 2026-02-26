<%@page import="com.bean.StudentBean1"%>
<%@page import="java.util.List"%>
<%@page import="com.dao.StudentDao1"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Modern Student Table</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Poppins', sans-serif;
        }

        body {
            min-height: 100vh;
            background: linear-gradient(135deg, #667eea, #764ba2);
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .table-wrapper {
            width: 100%;
            max-width: 1000px;
            background: rgba(255, 255, 255, 0.15);
            backdrop-filter: blur(12px);
            border-radius: 20px;
            padding: 30px;
            box-shadow: 0 15px 40px rgba(0,0,0,0.25);
            color: white;
        }

        .table-wrapper h2 {
            text-align: center;
            margin-bottom: 25px;
            font-weight: 600;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            overflow: hidden;
            border-radius: 15px;
            background: white;
            color: #333;
        }

        thead {
            background: #4e73df;
            color: white;
        }

        th, td {
            padding: 14px;
            text-align: center;
        }

        th {
            font-size: 14px;
            letter-spacing: 0.5px;
        }

        tbody tr {
            border-bottom: 1px solid #eee;
            transition: 0.3s ease;
        }

        tbody tr:hover {
            background: #f3f5ff;
            transform: scale(1.01);
        }

        tbody tr:last-child {
            border-bottom: none;
        }

        .badge {
            padding: 5px 10px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 500;
        }

        .active {
            background: #d4edda;
            color: #155724;
        }

        .btn {
            padding: 6px 12px;
            border: none;
            border-radius: 6px;
            font-size: 12px;
            cursor: pointer;
            margin: 2px;
            transition: 0.3s;
        }

        .edit {
            background: #36b9cc;
            color: white;
        }

        .edit:hover {
            background: #2c9faf;
        }

        .delete {
            background: #e74a3b;
            color: white;
        }

        .delete:hover {
            background: #c0392b;
        }

        @media(max-width: 768px) {
            table {
                font-size: 12px;
            }

            th, td {
                padding: 10px;
            }
        }
    </style>
</head>
<body>

    <div class="table-wrapper">
        <h2>Student Records</h2>

        <table>
            <thead>
                <tr>
                    <th>Student ID</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Email</th>
                    <th>Mobile</th>
                    <th>Address</th>
                    <th>Password</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>
        <%
        	List<StudentBean1> list=StudentDao1.getallStudents();
              for(StudentBean1 s: list){
       %>
      <tr>
      	<td><%=s.getSid() %> </td>
                     <td><%=s.getFname() %> </td>
                       <td><%= s.getLname() %></td>
                         <td><%=s.getEmail() %> </td>
                           <td><%=s.getMobile()%> </td>
                             <td><%=s.getAddress() %> </td>
                               <td> <%=s.getPassword() %> </td>
                               <td>
                               <form method="post" action="StudentController1" name="delete">
                     			   <button class="btn delete" type="submit" name="action" value="delete">Delete</button>
                     			   <input type="hidden" name="sid" value="<%= s.getSid()%>">
                               </form>
                               </td>
                                  <td> 	
                                  <form method="post" action="StudentController1">
                     			   <button class="btn edit" type="button" name="action">Edit</button>
                     			   <input type="hidden" name="edit" value="<%= s.getSid()%>">
                               </form>
                               </td>
                </tr>
      
                <% 
       }
                %>
            </tbody>
        </table>
    </div>

</body>
</html>