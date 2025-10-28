<%@ page import="java.util.*" %>
<html>
<head><title>Movies</title><link rel="stylesheet" href="style.css"></head>
<body>
<h2>Available Movies</h2>
<table>
<tr><th>Title</th><th>Showtime</th><th>Action</th></tr>
<%
List<String[]> movies = (List<String[]>) request.getAttribute("movies");
for(String[] m : movies){
%>
<tr>
<td><%= m[1] %></td>
<td><%= m[2] %></td>
<td>
<form action="book.jsp" method="get">
<input type="hidden" name="id" value="<%= m[0] %>">
<input type="submit" value="Book">
</form>
</td>
</tr>
<% } %>
</table>
</body>
</html>
