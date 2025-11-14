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
    int batchId = Integer.parseInt(request.getParameter("batchId"));
    ParticipantRepository repo = new ParticipantRepository();
    java.util.List<Participant> list = repo.getAll();
%>

<h2>Participants in Batch <%= batchId %></h2>

<table border="1">
<tr><th>ID</th><th>Name</th><th>Age</th></tr>

<%
for (Participant p : list) {
    if (p.getBatchId() == batchId) {
%>
<tr>
    <td><%= p.getId() %></td>
    <td><%= p.getName() %></td>
    <td><%= p.getAge() %></td>
</tr>
<% } } %>
</table>

</body>
</html>