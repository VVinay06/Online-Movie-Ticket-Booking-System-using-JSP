<%
String id = request.getParameter("id");
%>
<html>
<head><title>Book Ticket</title><link rel="stylesheet" href="style.css"></head>
<body>
<h2>Book Tickets</h2>
<form action="book" method="post">
<input type="hidden" name="movieId" value="<%= id %>">
<label>Seats:</label>
<input type="number" name="seats" min="1" required>
<input type="submit" value="Proceed to Payment">
</form>
</body>
</html>
