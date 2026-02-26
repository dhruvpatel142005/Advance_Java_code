<%@page import="com.bean.StudentBean"%>
<%@page import="com.dao.StudentDao"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Styled Table</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            background: #f4f6f9;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .table-container {
            width: 80%;
            max-width: 900px;
            background: #ffffff;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.1);
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        thead {
            background: #4e73df;
            color: white;
        }

        th, td {
            padding: 12px 15px;
            text-align: center;
        }

        th {
            font-weight: bold;
            font-size: 15px;
        }

        tbody tr {
            border-bottom: 1px solid #ddd;
            transition: 0.3s;
        }

        tbody tr:hover {
            background-color: #f1f3ff;
        }

        tbody tr:last-child {
            border-bottom: none;
        }

        td {
            font-size: 14px;
            color: #333;
        }
        table {
    width: 100%;
    border-collapse: collapse;
    font-family: Arial, sans-serif;
    background: #ffffff;
    box-shadow: 0 8px 20px rgba(0,0,0,0.1);
    border-radius: 8px;
    overflow: hidden;
}

thead {
    background: #4e73df;
    color: white;
}

th, td {
    padding: 12px 15px;
    text-align: center;
}

th {
    font-size: 15px;
    font-weight: bold;
}

tbody tr {
    border-bottom: 1px solid #ddd;
    transition: 0.3s;
}

tbody tr:hover {
    background-color: #f1f3ff;
}

tbody tr:last-child {
    border-bottom: none;
}

/* Delete Button Style */
form[name="delete"] {
    margin: 0;
}

input[type="submit"] {
    padding: 6px 12px;
    border: none;
    border-radius: 5px;
    background: #e74a3b;
    color: white;
    cursor: pointer;
    font-size: 13px;
    transition: 0.3s;
}

input[type="submit"]:hover {
    background: #c0392b;
    transform: scale(1.05);
}
    </style>
</head>
<body>

    <div class="table-container">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>First Name</th>
                    <th>Last Name</th>
                    <th>Email</th>
                    <th>Mobile</th>
                    <th>Address</th>
                    <th>Password</th>
                    <th>Delete</th>
                    <th>Edit</th>
                </tr>
            </thead>
            <tbody>
       <%
       List<StudentBean> list=StudentDao.getallstudent();
              for(StudentBean s: list){
       %>
                <tr>
                   <td><%=s.getSid() %> </td>
                     <td><%=s.getfname() %> </td>
                       <td><%=s.getlname() %> </td>
                         <td><%=s.getEmail() %> </td>
                           <td><%=s.getMobile()%> </td>
                             <td><%=s.getAddress() %> </td>
                               <td><%=s.getPassword() %> </td>
                               <td>
                              <form name="delete" method="post" action="StudentController">
                              	<input type="hidden" name=sid value="<%=s.getSid()%>">
                              	<input type="submit" name="action" value="DELETE"> 
                              </form>
                               </td>
                               <td>
                              <form  name="edit" method="post" action="StudentController">
                              	<input type="hidden" name=sid value="<%=s.getSid()%>">
                              	<input type="submit" name="action" value="edit"> 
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