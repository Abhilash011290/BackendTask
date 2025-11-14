<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.repository.ParticipantRepository, com.cisco.Participant" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    ParticipantRepository repo = new ParticipantRepository();
    java.util.List<Participant> list = repo.getAll();
%>

<h2>Participants</h2>

<table border="1">
<tr><th>ID</th><th>Name</th><th>Age</th><th>Batch</th><th>Delete</th></tr>

<% for (Participant p : list) { %>
<tr>
    <td><%= p.getId() %></td>
    <td><%= p.getName() %></td>
    <td><%= p.getAge() %></td>
    <td><%= p.getBatchId() %></td>
    <td><a href="participants?id=<%=p.getId()%>" 
           onclick="return confirm('Delete?')">Delete</a></td>
</tr>
<% } %>
</table>

</body>
</html>