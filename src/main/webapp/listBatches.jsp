<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.repository.BatchRepository, com.cisco.Batch" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    BatchRepository repo = new BatchRepository();
    java.util.List<Batch> list = repo.getAll();
%>

<h2>Batches</h2>

<table border="1">
<tr><th>ID</th><th>Name</th><th>Time</th></tr>

<% for (Batch b : list) { %>
<tr>
    <td><%= b.getId() %></td>
    <td><%= b.getBatchName() %></td>
    <td><%= b.getTime() %></td>
</tr>
<% } %>
</table>

</body>
</html>