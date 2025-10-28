<html>
<head><title>Payment</title><link rel="stylesheet" href="style.css"></head>
<body>
<h2>Payment Page</h2>
<p>Amount: ₹<%= request.getAttribute("amount") %></p>
<form action="pay" method="post">
<label>Name:</label><input type="text" name="name" required><br>
<label>Card Number:</label><input type="text" name="card" required><br>
<input type="submit" value="Pay">
</form>
</body>
</html>
